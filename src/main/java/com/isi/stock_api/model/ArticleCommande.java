package com.isi.stock_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "article_commande", indexes = {
        @Index(name = "idx_ac_commande", columnList = "commande_id"),
        @Index(name = "idx_ac_produit",  columnList = "produit_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ArticleCommande {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "commande_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_ac_commande"))
    private Commande commande;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "produit_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_ac_produit"))
    private Produit produit;

    @NotNull
    @Column(nullable = false)
    private Integer quantite;


    @NotNull
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal prixUnitaire;

    @NotNull
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal montantLigne;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist void prePersist(){ createdAt = Instant.now(); }
    @PreUpdate  void preUpdate(){  updatedAt = Instant.now(); }
}
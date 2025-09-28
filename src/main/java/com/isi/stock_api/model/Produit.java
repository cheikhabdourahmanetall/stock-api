package com.isi.stock_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "produit", uniqueConstraints = {
        @UniqueConstraint(name = "uk_produit_sku", columnNames = "sku")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Produit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String sku;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String nom;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "marque_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_produit_marque"))
    private Marque marque;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "categorie_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_produit_categorie"))
    private Categorie categorie;

    @NotNull
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal prixUnitaireHT;

    @Builder.Default
    @Column(nullable = false)
    private Boolean actif = true;

    @Column(length = 255)
    private String description;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist void prePersist(){ createdAt = Instant.now(); }
    @PreUpdate void preUpdate(){ updatedAt = Instant.now(); }
}
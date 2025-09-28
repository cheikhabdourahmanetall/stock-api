package com.isi.stock_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "commande", indexes = {
        @Index(name = "idx_commande_client", columnList = "client_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Commande {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_commande_client"))
    private Client client;


    @Column(length = 20)
    private String statut;

    @NotNull
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalHT;

    @NotNull
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalTTC;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist void prePersist(){ createdAt = Instant.now(); }
    @PreUpdate  void preUpdate(){  updatedAt = Instant.now(); }
}
package com.isi.stock_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "employe", indexes = {
        @Index(name = "idx_employe_magasin", columnList = "magasin_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Employe {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "magasin_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_employe_magasin"))
    private Magasin magasin;

    @NotBlank @Column(nullable = false, length = 120)
    private String nom;

    @NotBlank @Column(nullable = false, length = 120)
    private String prenom;

    @Column(length = 25)
    private String telephone;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist void prePersist(){ createdAt = Instant.now(); }
    @PreUpdate  void preUpdate(){  updatedAt = Instant.now(); }
}
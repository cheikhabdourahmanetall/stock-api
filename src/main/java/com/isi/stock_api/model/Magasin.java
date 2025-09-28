package com.isi.stock_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "magasin", uniqueConstraints = {
        @UniqueConstraint(name = "uk_magasin_code", columnNames = "code")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Magasin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 40)
    private String code;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String nom;

    @Column(length = 255)
    private String adresse;

    @Column(length = 100)
    private String ville;

    @Builder.Default
    @Column(nullable = false)
    private Boolean actif = true;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist void prePersist(){ createdAt = Instant.now(); }
    @PreUpdate void preUpdate(){ updatedAt = Instant.now(); }
}
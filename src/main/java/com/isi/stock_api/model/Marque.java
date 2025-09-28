package com.isi.stock_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "marque",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_marque_code", columnNames = "code"),
                @UniqueConstraint(name = "uk_marque_nom",  columnNames = "nom")
        }
)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Marque {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 40)
    private String code;

    @NotBlank
    @Column(nullable = false, length = 120)
    private String nom;

    @Column(length = 255)
    private String description;

    @Builder.Default
    @Column(nullable = false)
    private Boolean actif = true;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist
    void prePersist() { createdAt = Instant.now(); }

    @PreUpdate
    void preUpdate() { updatedAt = Instant.now(); }
}
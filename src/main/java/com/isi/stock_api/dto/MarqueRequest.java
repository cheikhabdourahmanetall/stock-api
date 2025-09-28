package com.isi.stock_api.dto;

import jakarta.validation.constraints.NotBlank;

public record MarqueRequest(
        @NotBlank String code,
        @NotBlank String nom,
        String description,
        Boolean actif
) {}
package com.isi.stock_api.dto;

public record MarqueResponse(
        Long id, String code, String nom, String description, Boolean actif
) {}
package com.isi.stock_api.dto;

import java.math.BigDecimal;

public record ProduitResponse(
        Long id, String sku, String nom, BigDecimal prixUnitaireHT
) {}
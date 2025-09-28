package com.isi.stock_api.mapper;


import com.isi.stock_api.dto.MarqueRequest;
import com.isi.stock_api.dto.MarqueResponse;
import com.isi.stock_api.model.Marque;

public final class MarqueMapper {
    private MarqueMapper() {}

    public static Marque toEntity(MarqueRequest r) {
        return Marque.builder()
                .code(r.code())
                .nom(r.nom())
                .description(r.description())
                .actif(r.actif() == null ? true : r.actif())
                .build();
    }

    public static void updateEntity(Marque m, MarqueRequest r) {
        if (r.code()!=null) m.setCode(r.code());
        if (r.nom()!=null)  m.setNom(r.nom());
        m.setDescription(r.description());
        if (r.actif()!=null) m.setActif(r.actif());
    }

    public static MarqueResponse toDto(Marque m) {
        return new MarqueResponse(
                m.getId(), m.getCode(), m.getNom(), m.getDescription(), m.getActif()
        );
    }
}
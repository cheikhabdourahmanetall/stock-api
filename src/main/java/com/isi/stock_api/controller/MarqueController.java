package com.isi.stock_api.controller;

import com.isi.stock_api.dto.MarqueRequest;
import com.isi.stock_api.dto.MarqueResponse;
import com.isi.stock_api.service.MarqueService;
import com.isi.stock_api.util.ApiResponse;
import com.isi.stock_api.util.Constants;
import com.isi.stock_api.util.PageResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Gestion des Marques", description = "Permet de gérer le cycle complet des marques.")
@RestController
@RequestMapping("/api/marques")
@RequiredArgsConstructor
public class MarqueController {

    private final MarqueService service;

    @Operation(summary = "Créer une nouvelle marque")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<MarqueResponse> creer(@Valid @RequestBody MarqueRequest requete, HttpServletRequest http) {
        var data = service.create(requete);
        return ApiResponse.of(data, Constants.MARQUE_CREATED, http.getRequestURI());
    }

    @Operation(summary = "Ajouter une marque (alias PUT)")
    @PutMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<MarqueResponse> creerAliasPut(@Valid @RequestBody MarqueRequest requete, HttpServletRequest http) {
        var data = service.create(requete);
        return ApiResponse.of(data, Constants.MARQUE_CREATED, http.getRequestURI());
    }

    @Operation(summary = "Lister les marques")
    @GetMapping
    public PageResponse<MarqueResponse> lister(@ParameterObject Pageable pageable) {
        Page<MarqueResponse> page = service.list(pageable);
        return PageResponse.from(page);
    }

    @Operation(summary = "Consulter une marque")
    @GetMapping("/{id}")
    public ApiResponse<MarqueResponse> consulter(@PathVariable Long id, HttpServletRequest http) {
        var data = service.get(id);
        return ApiResponse.of(data, "Consultation réussie", http.getRequestURI());
    }

    @Operation(summary = "Mettre à jour une marque")
    @PutMapping("/{id}")
    public ApiResponse<MarqueResponse> modifier(@PathVariable Long id, @Valid @RequestBody MarqueRequest requete, HttpServletRequest http) {
        var data = service.update(id, requete);
        return ApiResponse.of(data, Constants.MARQUE_UPDATED, http.getRequestURI());
    }

    @Operation(summary = "Supprimer une marque")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        service.delete(id);
    }

    @Operation(summary = "Rechercher des marques")
    @GetMapping("/search")
    public ApiResponse<?> rechercher(@RequestParam("q") String q, HttpServletRequest http) {
        var data = service.search(q);
        return ApiResponse.of(data, "Résultats de la recherche", http.getRequestURI());
    }

    @Operation(summary = "Lister les produits d’une marque")
    @GetMapping("/{id}/produits")
    public ApiResponse<?> produits(@PathVariable Long id, HttpServletRequest http) {
        var data = service.produitsByMarque(id);
        return ApiResponse.of(data, "Produits de la marque", http.getRequestURI());
    }

    @Operation(summary = "Lister les catégories des produits d’une marque")
    @GetMapping("/{id}/categories")
    public ApiResponse<?> categories(@PathVariable Long id, HttpServletRequest http) {
        var data = service.categoriesByMarque(id);
        return ApiResponse.of(data, "Catégories de la marque", http.getRequestURI());
    }
}
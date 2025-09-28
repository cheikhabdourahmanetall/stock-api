package com.isi.stock_api.service;

import com.isi.stock_api.dto.CategorieResponse;
import com.isi.stock_api.dto.MarqueRequest;
import com.isi.stock_api.dto.MarqueResponse;
import com.isi.stock_api.dto.ProduitResponse;
import com.isi.stock_api.mapper.MarqueMapper;
import com.isi.stock_api.model.Categorie;
import com.isi.stock_api.model.Marque;
import com.isi.stock_api.model.Produit;
import com.isi.stock_api.repository.CategorieRepository;
import com.isi.stock_api.repository.MarqueRepository;
import com.isi.stock_api.repository.ProduitRepository;
import com.isi.stock_api.util.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MarqueService {

    private final MarqueRepository repo;
    private final ProduitRepository produitRepo;
    private final CategorieRepository categorieRepo;

    public MarqueResponse create(MarqueRequest req) {
        if (repo.existsByCode(req.code()))
            throw new DataIntegrityViolationException("Code déjà utilisé");
        if (repo.existsByNom(req.nom()))
            throw new DataIntegrityViolationException("Nom déjà utilisé");
        Marque saved = repo.save(MarqueMapper.toEntity(req));
        return MarqueMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public Page<MarqueResponse> list(Pageable pageable) {
        return repo.findAll(pageable).map(MarqueMapper::toDto);
    }

    @Transactional(readOnly = true)
    public MarqueResponse get(Long id) {
        Marque m = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Marque introuvable"));
        return MarqueMapper.toDto(m);
    }

    public MarqueResponse update(Long id, MarqueRequest req) {
        Marque m = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Marque introuvable"));
        MarqueMapper.updateEntity(m, req);
        return MarqueMapper.toDto(m);
    }

    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Marque introuvable");
        repo.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<MarqueResponse> search(String q) {
        return repo.findByNomContainingIgnoreCaseOrCodeContainingIgnoreCase(q, q)
                .stream().map(MarqueMapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ProduitResponse> produitsByMarque(Long marqueId) {
        if (!repo.existsById(marqueId)) throw new NotFoundException("Marque introuvable");
        List<Produit> produits = produitRepo.findByMarqueId(marqueId);
        return produits.stream()
                .map(p -> new ProduitResponse(p.getId(), p.getSku(), p.getNom(), p.getPrixUnitaireHT()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<CategorieResponse> categoriesByMarque(Long marqueId) {
        if (!repo.existsById(marqueId)) throw new NotFoundException("Marque introuvable");
        List<Categorie> cats = categorieRepo.findDistinctByMarqueId(marqueId);
        return cats.stream()
                .map(c -> new CategorieResponse(c.getId(), c.getCode(), c.getLibelle()))
                .toList();
    }
}
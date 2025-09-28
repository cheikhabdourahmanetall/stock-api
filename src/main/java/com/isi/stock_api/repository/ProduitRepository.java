package com.isi.stock_api.repository;

import com.isi.stock_api.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    List<Produit> findByMarqueId(Long marqueId);
}
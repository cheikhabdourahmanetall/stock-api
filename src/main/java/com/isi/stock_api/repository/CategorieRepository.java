package com.isi.stock_api.repository;

import com.isi.stock_api.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    @Query("select distinct p.categorie from Produit p where p.marque.id = :marqueId")
    List<Categorie> findDistinctByMarqueId(Long marqueId);
}
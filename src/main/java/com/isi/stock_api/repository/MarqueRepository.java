package com.isi.stock_api.repository;

import com.isi.stock_api.model.Marque;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MarqueRepository extends JpaRepository<Marque, Long> {
    boolean existsByCode(String code);
    boolean existsByNom(String nom);
    List<Marque> findByNomContainingIgnoreCaseOrCodeContainingIgnoreCase(String nom, String code);
}
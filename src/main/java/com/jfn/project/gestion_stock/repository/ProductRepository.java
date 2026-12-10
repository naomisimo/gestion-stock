package com.jfn.project.gestion_stock.repository;

import com.jfn.project.gestion_stock.beans.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Produit, Integer> {
	
	List<Produit> findByStatut(int statut);
    
    @Query("SELECT p FROM Produit p WHERE p.statut = :statut")
    List<Produit> findProduitsByStatut(@Param("statut") int statut);
}
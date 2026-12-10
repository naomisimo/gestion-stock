package com.jfn.project.gestion_stock.repository;

import com.jfn.project.gestion_stock.beans.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Integer> {
    
    // Trouver les commandes d'un client
    List<Commande> findByIdClient_IdClient(Integer idClient);
    
    // ✅ RECHERCHE : Correction de la syntaxe JPQL avec CONCAT
    @Query("SELECT c FROM Commande c WHERE c.idClient.nomClient LIKE CONCAT('%', :keyword, '%') OR c.idClient.prenomClient LIKE CONCAT('%', :keyword, '%')")
    List<Commande> searchByClient(@Param("keyword") String keyword);
}
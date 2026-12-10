package com.jfn.project.gestion_stock.repository;

import com.jfn.project.gestion_stock.beans.Contenir;
import com.jfn.project.gestion_stock.beans.ContenirPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContenirRepository extends JpaRepository<Contenir, ContenirPK> {
    List<Contenir> findByContenirPK_NumCommande(int numCommande);
}

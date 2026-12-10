package com.jfn.project.gestion_stock.controllers;

import com.jfn.project.gestion_stock.beans.Contenir;
import com.jfn.project.gestion_stock.repository.service.ContenirService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/Contenirs")
public class ContenirController {

    @Autowired
    private ContenirService contenirService;

    // ✅ CREATE : POST /Contenirs/{numCommande}/{idProduit}
    // On ajoute @RequestBody pour récupérer la quantité (qte) envoyée en JSON
    @PostMapping("/{numCommande}/{idProduit}")
    public ResponseEntity<?> ajouter(
            @PathVariable int numCommande, 
            @PathVariable int idProduit,
            @RequestBody AjoutRequest request) { // <--- NOUVEAU
        
        try {
            // On passe maintenant la quantité au service
            Contenir contenu = contenirService.ajouter(numCommande, idProduit, request.getQte());
            return ResponseEntity.status(201).body(contenu);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // READ ALL
    @GetMapping("/getAllContenirs")
    public ResponseEntity<List<Contenir>> getAll() {
        return ResponseEntity.ok(contenirService.getAll());
    }

    // Produits d'une commande
    @GetMapping("/commande/{numCommande}")
    public ResponseEntity<List<Contenir>> getByCommande(@PathVariable int numCommande) {
        return ResponseEntity.ok(contenirService.getByCommande(numCommande));
    }

    // READ ONE
    @GetMapping("/{numCommande}/{idProduit}")
    public ResponseEntity<Contenir> getOne(@PathVariable int numCommande, @PathVariable int idProduit) {
        return contenirService.getOne(numCommande, idProduit)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ UPDATE : Modifier la quantité (NOUVEAU, très utile maintenant)
    @PutMapping("/{numCommande}/{idProduit}")
    public ResponseEntity<?> updateQte(
            @PathVariable int numCommande,
            @PathVariable int idProduit,
            @RequestBody AjoutRequest request) {
        try {
            Contenir misAJour = contenirService.mettreAJourQuantite(numCommande, idProduit, request.getQte());
            return ResponseEntity.ok(misAJour);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE
    @DeleteMapping("/{numCommande}/{idProduit}")
    public ResponseEntity<Void> supprimer(@PathVariable int numCommande, @PathVariable int idProduit) {
        try {
            contenirService.supprimer(numCommande, idProduit);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ==========================================================
    // Classe interne simple pour recevoir le JSON de Postman
    // ==========================================================
    public static class AjoutRequest {
        private int qte;

        public int getQte() {
            return qte;
        }

        public void setQte(int qte) {
            this.qte = qte;
        }
    }
}
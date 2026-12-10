package com.jfn.project.gestion_stock.controllers;

import com.jfn.project.gestion_stock.beans.Commande;
import com.jfn.project.gestion_stock.repository.service.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/Commandes") // <-- C'est ici que ça change : /Commandes et non /Clients
public class CommandeController {

    @Autowired
    private CommandeService commandeService; // <-- On utilise CommandeService, pas ClientService

    // CREATE : POST /Commandes
    @PostMapping
    public ResponseEntity<Commande> createCommande(@RequestBody Commande commande) {
        return ResponseEntity.status(201).body(commandeService.saveCommande(commande));
    }

    // READ ALL : GET /Commandes/getAllCommandes
    @GetMapping("/getAllCommandes")
    public ResponseEntity<List<Commande>> getAllCommandes() {
        return ResponseEntity.ok(commandeService.getAllCommandes());
    }

    // RECHERCHE : GET /Commandes/search?num=123 (ou par date, selon omn service) 
   
    @GetMapping("/search")
    public ResponseEntity<List<Commande>> search(@RequestParam String keyword) {
        return ResponseEntity.ok(commandeService.search(keyword)); 
    }

    // READ BY ID : GET /Commandes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Commande> getCommandeById(@PathVariable Integer id) {
        return commandeService.getCommandeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE : PUT /Commandes/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Commande> updateCommande(@PathVariable Integer id, @RequestBody Commande details) {
        try {
            return ResponseEntity.ok(commandeService.updateCommande(id, details));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE : DELETE /Commandes/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommande(@PathVariable Integer id) {
        try {
            commandeService.deleteCommande(id);
            return ResponseEntity.noContent().build(); 
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
package com.jfn.project.gestion_stock.controllers;

import com.jfn.project.gestion_stock.beans.Produit;
import com.jfn.project.gestion_stock.repository.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // CREATE
    @PostMapping
    public ResponseEntity<Produit> createProduct(@RequestBody Produit produit) {
        
        if (produit.getStatut() == 0) {
            produit.setStatut(ProductService.STATUT_ACTIF);
        }
        Produit savedProduct = productService.saveProduct(produit);
        return ResponseEntity.status(201).body(savedProduct);
    }

    // READ ALL (tous les produits)
    @GetMapping("/getAllProducts")
    public ResponseEntity<List<Produit>> getAllProducts() {
        List<Produit> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    // Récupérer les produits ACTIFS
    @GetMapping("/actifs")
    public ResponseEntity<List<Produit>> getProduitsActifs() {
        List<Produit> produits = productService.getProduitsActifs();
        return ResponseEntity.ok(produits);
    }

    // Récupérer les produits ARCHIVÉS
    @GetMapping("/archives")
    public ResponseEntity<List<Produit>> getProduitsArchivés() {
        List<Produit> produits = productService.getProduitsArchivés();
        return ResponseEntity.ok(produits);
    }

    // Archiver un produit
    @PutMapping("/{id}/archiver")
    public ResponseEntity<Produit> archiverProduit(@PathVariable Integer id) {
        try {
            Produit produitArchive = productService.archiverProduit(id);
            return ResponseEntity.ok(produitArchive);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // desarchiver un produit
    @PutMapping("/{id}/desarchiver")
    public ResponseEntity<Produit> desarchiverProduit(@PathVariable Integer id) {
        try {
            Produit produitActif = productService.desarchiverProduit(id);
            return ResponseEntity.ok(produitActif);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Produit> getProductById(@PathVariable Integer id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Produit> updateProduct(@PathVariable Integer id, @RequestBody Produit produitDetails) {
        try {
            Produit updatedProduct = productService.updateProduct(id, produitDetails);
            return ResponseEntity.ok(updatedProduct);
        } catch (RuntimeException e) { 
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Augmenter le prix de tous les produits de 100f
    @PutMapping("/augmenter-prix")
    public ResponseEntity<List<Produit>> augmenterPrix() {
        List<Produit> produitsMisAJour = productService.augmenterPrixTousProduits();
        return ResponseEntity.ok(produitsMisAJour);
    }
}
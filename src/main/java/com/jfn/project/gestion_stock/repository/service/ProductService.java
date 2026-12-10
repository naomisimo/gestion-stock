package com.jfn.project.gestion_stock.repository.service;

import com.jfn.project.gestion_stock.beans.Produit;
import com.jfn.project.gestion_stock.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Constantes pour les statuts
    public static final int STATUT_ACTIF = 0;
    public static final int STATUT_ARCHIVÉ = 1;

    // CREATE / UPDATE
    public Produit saveProduct(Produit produit) {
        return productRepository.save(produit);
    }

    // READ ALL (tous les produits)
    public List<Produit> getAllProducts() {
        return productRepository.findAll();
    }

   
    public List<Produit> getProduitsActifs() {
        return productRepository.findByStatut(STATUT_ACTIF);
    }

    // Récupérer les produits ARCHIVÉS uniquement
    public List<Produit> getProduitsArchivés() {
        return productRepository.findByStatut(STATUT_ARCHIVÉ);
    }

    // Archiver (changer son statut à 1)
    @Transactional
    public Produit archiverProduit(Integer id) {
        Produit produit = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
        produit.setStatut(STATUT_ARCHIVÉ);
        return productRepository.save(produit);
    }

    // Désarchiver un produit (remettre son statut à 0)
    @Transactional
    public Produit desarchiverProduit(Integer id) {
        Produit produit = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
        produit.setStatut(STATUT_ACTIF);
        return productRepository.save(produit);
    }

    // READ BY ID
    public Optional<Produit> getProductById(Integer id) {
        return productRepository.findById(id);
    }

    // UPDATE
    public Produit updateProduct(Integer id, Produit produitDetails) {
        Produit produit = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
        
        produit.setNomProduit(produitDetails.getNomProduit());
        produit.setStock(produitDetails.getStock());
        produit.setPrixProduit(produitDetails.getPrixProduit());
        produit.setCategorie(produitDetails.getCategorie());
       
        return productRepository.save(produit);
    }

    // DELETE (suppression définitive)
    public void deleteProduct(Integer id) {
        Produit produit = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
        productRepository.delete(produit);
    }

    // Augmenter le prix de tous les produits de 100f
    @Transactional
    public List<Produit> augmenterPrixTousProduits() {
        List<Produit> listeProduits = productRepository.findAll();
        for (Produit produit : listeProduits) {
            produit.setPrixProduit(produit.getPrixProduit() + 100);
            productRepository.save(produit);
        }
        return listeProduits;
    }
}
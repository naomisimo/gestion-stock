package com.jfn.project.gestion_stock.repository.service;

import com.jfn.project.gestion_stock.beans.Commande;
import com.jfn.project.gestion_stock.beans.Contenir;
import com.jfn.project.gestion_stock.beans.ContenirPK;
import com.jfn.project.gestion_stock.beans.Produit; // ✅ Import ajouté
import com.jfn.project.gestion_stock.repository.CommandeRepository;
import com.jfn.project.gestion_stock.repository.ContenirRepository;
import com.jfn.project.gestion_stock.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // ✅ Import ajouté
import java.util.List;
import java.util.Optional;

@Service
public class ContenirService {

    @Autowired
    private ContenirRepository contenirRepository;

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private ProductRepository productRepository;

    // CREATE : ajouter un produit à une commande AVEC sa quantité
    @Transactional
    public Contenir ajouter(int numCommande, int idProduit, int qte) {
        // 1. Vérifier que la commande existe
        Commande commande = commandeRepository.findById(numCommande)
                .orElseThrow(() -> new IllegalArgumentException("Commande introuvable : " + numCommande));
        
        // 2. Vérifier que le produit existe et récupérer ses infos (notamment le prix)
        Produit produit = productRepository.findById(idProduit)
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable : " + idProduit));
        
        // 3. Créer la clé composite
        ContenirPK pk = new ContenirPK(idProduit, numCommande);
        
        // 4. Vérifier si la ligne existe déjà
        if (contenirRepository.existsById(pk)) {
            throw new IllegalArgumentException("Ce produit est déjà dans la commande. Utilisez la méthode de mise à jour pour changer la quantité.");
        }
        
        // 5. ✅ UTILISER LE NOUVEAU CONSTRUCTEUR : on passe la qte et le prix du produit au moment de la commande
        Contenir c = new Contenir(idProduit, numCommande, qte, produit.getPrixProduit());
        
        // 6. Lier la commande (propre pour JPA)
        c.setCommande(commande);
        
        // 7. Sauvegarder
        return contenirRepository.save(c);
    }

    // READ ALL
    public List<Contenir> getAll() {
        return contenirRepository.findAll();
    }

    // READ : Lignes d'une commande spécifique
    public List<Contenir> getByCommande(int numCommande) {
        return contenirRepository.findByContenirPK_NumCommande(numCommande);
    }

    // READ ONE : Une ligne spécifique
    public Optional<Contenir> getOne(int numCommande, int idProduit) {
        return contenirRepository.findById(new ContenirPK(idProduit, numCommande));
    }

    //  UPDATE : Modifier la quantité d'un produit dans une commande (NOUVEAU)
    @Transactional
    public Contenir mettreAJourQuantite(int numCommande, int idProduit, int nouvelleQte) {
        ContenirPK pk = new ContenirPK(idProduit, numCommande);
        Contenir c = contenirRepository.findById(pk)
                .orElseThrow(() -> new RuntimeException("Ligne introuvable dans la commande"));
        
        c.setQte(nouvelleQte);
        return contenirRepository.save(c);
    }

    // DELETE : retirer un produit d'une commande
    @Transactional
    public void supprimer(int numCommande, int idProduit) {
        ContenirPK pk = new ContenirPK(idProduit, numCommande);
        Contenir c = contenirRepository.findById(pk)
                .orElseThrow(() -> new RuntimeException("Ligne introuvable"));
        contenirRepository.delete(c);
    }
    // RECHERCHE
    public List<Commande> search(String keyword) {
        return commandeRepository.searchByClient(keyword);
    }
}
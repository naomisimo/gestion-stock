package com.jfn.project.gestion_stock.repository.service;

import com.jfn.project.gestion_stock.beans.Client;
import com.jfn.project.gestion_stock.beans.Commande;
import com.jfn.project.gestion_stock.repository.ClientRepository;
import com.jfn.project.gestion_stock.repository.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private ClientRepository clientRepository;

    // Vérifie que le client envoyé existe vraiment
    private Client chargerClient(Client c) {
        if (c == null || c.getIdClient() == null) {
            throw new IllegalArgumentException("Le client (idClient) est obligatoire");
        }
        return clientRepository.findById(c.getIdClient())
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable : " + c.getIdClient()));
    }

    // CREATE
    public Commande saveCommande(Commande commande) {
        commande.setIdClient(chargerClient(commande.getIdClient()));
        if (commande.getDateCommande() == null) {
            commande.setDateCommande(new Date());
        }
        return commandeRepository.save(commande);
    }

    // READ ALL
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    // READ BY ID
    public Optional<Commande> getCommandeById(Integer id) {
        return commandeRepository.findById(id);
    }

    // Commandes d'un client
    public List<Commande> getCommandesByClient(Integer idClient) {
        return commandeRepository.findByIdClient_IdClient(idClient);
    }

    // ✅ RECHERCHE (C'EST CETTE MÉTHODE QUI MANQUAIT !)
    public List<Commande> search(String keyword) {
        return commandeRepository.searchByClient(keyword);
    }

    // UPDATE
    public Commande updateCommande(Integer id, Commande details) {
        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée avec le numéro : " + id));
        if (details.getDateCommande() != null) {
            commande.setDateCommande(details.getDateCommande());
        }
        if (details.getIdClient() != null) {
            commande.setIdClient(chargerClient(details.getIdClient()));
        }
        return commandeRepository.save(commande);
    }

    // DELETE (supprime aussi ses lignes "contenir" grâce au cascade ou à la base de données)
    public void deleteCommande(Integer id) {
        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée avec le numéro : " + id));
        commandeRepository.delete(commande);
    }
}
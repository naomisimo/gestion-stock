package com.jfn.project.gestion_stock.repository.service;

import com.jfn.project.gestion_stock.beans.Client;
import com.jfn.project.gestion_stock.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    // CREATE
    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }

    // READ ALL
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // READ BY ID
    public Optional<Client> getClientById(Integer id) {
        return clientRepository.findById(id);
    }

    // RECHERCHE PAR NOM
    public List<Client> searchByNom(String nom) {
        return clientRepository.findByNomClientContainingIgnoreCase(nom);
    }

    // UPDATE
    public Client updateClient(Integer id, Client details) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec l'id : " + id));
        client.setNomClient(details.getNomClient());
        client.setPrenomClient(details.getPrenomClient());
        return clientRepository.save(client);
    }

    // DELETE (supprime aussi ses commandes)
    public void deleteClient(Integer id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec l'id : " + id));
        clientRepository.delete(client);
    }
}

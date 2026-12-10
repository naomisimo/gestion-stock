package com.jfn.project.gestion_stock.beans;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "produit")
public class Produit implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @Column(name = "id_produit")
    private Integer idProduit;
    
    @Column(name = "nom_produit")
    private String nomProduit;
    
    @Column(name = "stock")
    private int stock;
    
    @Column(name = "prix_produit")
    private int prixProduit;
    
    @Column(name = "categorie")
    private String categorie;

    // ✅ NOUVEAU CHAMP : statut (0 = Actif, 1 = Archivé)
    @Column(name = "statut")
    private int statut;

    // Constructeurs
    public Produit() {}

    public Produit(Integer idProduit) {
        this.idProduit = idProduit;
    }

    // Getters et Setters existants...
    public Integer getIdProduit() { return idProduit; }
    public void setIdProduit(Integer idProduit) { this.idProduit = idProduit; }

    public String getNomProduit() { return nomProduit; }
    public void setNomProduit(String nomProduit) { this.nomProduit = nomProduit; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getPrixProduit() { return prixProduit; }
    public void setPrixProduit(int prixProduit) { this.prixProduit = prixProduit; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    // ✅ NOUVEAUX Getters et Setters pour le statut
    public int getStatut() {
        return statut;
    }

    public void setStatut(int statut) {
        this.statut = statut;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProduit != null ? idProduit.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Produit)) return false;
        Produit other = (Produit) object;
        if ((this.idProduit == null && other.idProduit != null) || 
            (this.idProduit != null && !this.idProduit.equals(other.idProduit))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Produit[id=" + idProduit + ", nom=" + nomProduit + ", statut=" + statut + "]";
    }
}
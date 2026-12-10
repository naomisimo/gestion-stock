package com.jfn.project.gestion_stock.beans;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "contenir")
@NamedQueries({
    @NamedQuery(name = "Contenir.findAll", query = "SELECT c FROM Contenir c"),
    @NamedQuery(name = "Contenir.findByIdProduit", query = "SELECT c FROM Contenir c WHERE c.contenirPK.idProduit = :idProduit"),
    @NamedQuery(name = "Contenir.findByNumCommande", query = "SELECT c FROM Contenir c WHERE c.contenirPK.numCommande = :numCommande")
})
public class Contenir implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @EmbeddedId
    protected ContenirPK contenirPK;
    
    @JoinColumn(name = "num_commande", referencedColumnName = "num_commande", insertable = false, updatable = false)
    @JsonIgnore
    @ManyToOne(optional = false)
    private Commande commande;

    // ==========================================
    // ✅ NOUVEAUX CHAMPS AJOUTÉS ICI
    // ==========================================
    @Column(name = "qte")
    private int qte;

    @Column(name = "prix_achat")
    private int prixAchat; // Utilisez 'double' si vous voulez des centimes
    // ==========================================

    public Contenir() {
    }

    public Contenir(ContenirPK contenirPK) {
        this.contenirPK = contenirPK;
    }

    // ✅ CONSTRUCTEUR PRATIQUE MIS À JOUR
    public Contenir(int idProduit, int numCommande, int qte, int prixAchat) {
        this.contenirPK = new ContenirPK(idProduit, numCommande);
        this.qte = qte;
        this.prixAchat = prixAchat;
    }

    public ContenirPK getContenirPK() {
        return contenirPK;
    }

    public void setContenirPK(ContenirPK contenirPK) {
        this.contenirPK = contenirPK;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    //  GETTERS ET SETTERS DES NOUVEAUX CHAMPS
    public int getQte() {
        return qte;
    }

    public void setQte(int qte) {
        this.qte = qte;
    }

    public int getPrixAchat() {
        return prixAchat;
    }

    public void setPrixAchat(int prixAchat) {
        this.prixAchat = prixAchat;
    }

    // MÉTHODES PRATIQUES (pour éviter d'écrire getContenirPK().getIdProduit() partout)
    public int getIdProduit() {
        return this.contenirPK.getIdProduit();
    }

    public int getNumCommande() {
        return this.contenirPK.getNumCommande();
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (contenirPK != null ? contenirPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Contenir)) {
            return false;
        }
        Contenir other = (Contenir) object;
        if ((this.contenirPK == null && other.contenirPK != null) || 
            (this.contenirPK != null && !this.contenirPK.equals(other.contenirPK))) {
            return false;
        }
        return true;
    }

    //toString MIS À JOUR pour afficher les nouvelles informations
    @Override
    public String toString() {
        return "gestion_stock.Contenir[ numCommande=" + getNumCommande() + 
               ", idProduit=" + getIdProduit() + 
               ", qte=" + qte + 
               ", prixAchat=" + prixAchat + " ]";
    }
}
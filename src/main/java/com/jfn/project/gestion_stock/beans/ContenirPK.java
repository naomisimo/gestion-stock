/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jfn.project.gestion_stock.beans;

import java.io.Serializable;
import java.util.List;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 *
 * @author user
 */
@Embeddable
public class ContenirPK implements Serializable {
    @Basic(optional = false)
    @Column(name = "id_produit")
    private int idProduit;
    @Basic(optional = false)
    @Column(name = "num_commande")
    private int numCommande;

    public ContenirPK() {
    }

    public ContenirPK(int idProduit, int numCommande) {
        this.idProduit = idProduit;
        this.numCommande = numCommande;
    }

    public int getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(int idProduit) {
        this.idProduit = idProduit;
    }

    public int getNumCommande() {
        return numCommande;
    }

    public void setNumCommande(int numCommande) {
        this.numCommande = numCommande;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idProduit;
        hash += (int) numCommande;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ContenirPK)) {
            return false;
        }
        ContenirPK other = (ContenirPK) object;
        if (this.idProduit != other.idProduit) {
            return false;
        }
        if (this.numCommande != other.numCommande) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gestion_stock.ContenirPK[ idProduit=" + idProduit + ", numCommande=" + numCommande + " ]";
    }
    
}

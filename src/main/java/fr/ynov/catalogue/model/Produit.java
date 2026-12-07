package fr.ynov.catalogue.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomProduit;
    private String reference;
    private double prixUnitaire;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private double prixAchat;
    private int stock;
    private String categorie;
    private LocalDateTime dateCreation;
    private int statutCode; // 1 = en vente, 2 = epuise, 3 = retire du catalogue

    public Produit() {
    }

    public Produit(String nomProduit, String reference, double prixUnitaire, double prixAchat, int stock,
                   String categorie, LocalDateTime dateCreation, int statutCode) {
        this.nomProduit = nomProduit;
        this.reference = reference;
        this.prixUnitaire = prixUnitaire;
        this.prixAchat = prixAchat;
        this.stock = stock;
        this.categorie = categorie;
        this.dateCreation = dateCreation;
        this.statutCode = statutCode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public double getPrixAchat() {
        return prixAchat;
    }

    public void setPrixAchat(double prixAchat) {
        this.prixAchat = prixAchat;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public int getStatutCode() {
        return statutCode;
    }

    public void setStatutCode(int statutCode) {
        this.statutCode = statutCode;
    }
}

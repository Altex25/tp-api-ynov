package fr.ynov.catalogue.exception;

public class ProduitNotFoundException extends RuntimeException {
    public ProduitNotFoundException(Long id) {
        super("Produit " + id + " introuvable");
    }
}

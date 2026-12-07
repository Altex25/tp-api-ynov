package fr.ynov.catalogue.exception;

public class ReferenceDejaUtiliseeException extends RuntimeException {
    public ReferenceDejaUtiliseeException(String reference) {
        super("Un produit avec la reference " + reference + " existe deja");
    }
}

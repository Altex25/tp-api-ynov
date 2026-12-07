package fr.ynov.catalogue.dto;

/** Criteres de recherche, tous optionnels. */
public record ProduitSearchRequest(String categorie, String motCle) {
}

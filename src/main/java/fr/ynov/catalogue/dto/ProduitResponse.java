package fr.ynov.catalogue.dto;

import java.time.LocalDateTime;

/** Vue publique d'un produit : le prix d'achat n'y figure volontairement pas. */
public record ProduitResponse(
        Long id,
        String nomProduit,
        String reference,
        double prixUnitaire,
        int stock,
        String categorie,
        LocalDateTime dateCreation,
        int statutCode
) {
}

package fr.ynov.catalogue.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/** Corps des requetes de creation et de modification d'un produit. */
public record ProduitRequest(
        @NotBlank @Size(max = 150) String nomProduit,
        @NotBlank @Size(max = 50) String reference,
        @NotNull @PositiveOrZero Double prixUnitaire,
        @NotNull @PositiveOrZero Double prixAchat,
        @NotNull @PositiveOrZero Integer stock,
        @NotBlank @Size(max = 100) String categorie,
        @NotNull @Min(1) @Max(3) Integer statutCode // 1 = en vente, 2 = epuise, 3 = retire du catalogue
) {
}

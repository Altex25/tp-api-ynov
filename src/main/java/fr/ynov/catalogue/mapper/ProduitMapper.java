package fr.ynov.catalogue.mapper;

import fr.ynov.catalogue.dto.ProduitRequest;
import fr.ynov.catalogue.dto.ProduitResponse;
import fr.ynov.catalogue.model.Produit;
import org.springframework.stereotype.Component;

@Component
public class ProduitMapper {

    public ProduitResponse toResponse(Produit p) {
        return new ProduitResponse(p.getId(), p.getNomProduit(), p.getReference(), p.getPrixUnitaire(),
                p.getStock(), p.getCategorie(), p.getDateCreation(), p.getStatutCode());
    }

    /** Copie les champs du DTO dans l'entite (id et date de creation inchanges). */
    public void apply(ProduitRequest r, Produit p) {
        p.setNomProduit(r.nomProduit());
        p.setReference(r.reference());
        p.setPrixUnitaire(r.prixUnitaire());
        p.setPrixAchat(r.prixAchat());
        p.setStock(r.stock());
        p.setCategorie(r.categorie());
        p.setStatutCode(r.statutCode());
    }

    public Produit toEntity(ProduitRequest r) {
        Produit p = new Produit();
        apply(r, p);
        return p;
    }
}

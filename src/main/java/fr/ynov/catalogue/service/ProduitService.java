package fr.ynov.catalogue.service;

import fr.ynov.catalogue.model.Produit;
import fr.ynov.catalogue.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ProduitService {

    @Autowired
    ProduitRepository repo;

    @Transactional(readOnly = true)
    public Page<Produit> tous(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public List<Produit> listerTous() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Produit trouver(Long id) {
        return repo.findById(id).orElseThrow(() -> introuvable(id));
    }

    public Produit creer(Produit p) {
        if (repo.existsByReference(p.getReference())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un produit avec la reference " + p.getReference() + " existe deja");
        }
        p.setId(null);
        p.setDateCreation(LocalDateTime.now());
        return repo.save(p);
    }

    public Produit modifier(Long id, Produit p) {
        Produit existant = trouver(id);
        if (repo.existsByReferenceAndIdNot(p.getReference(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un produit avec la reference " + p.getReference() + " existe deja");
        }
        existant.setNomProduit(p.getNomProduit());
        existant.setReference(p.getReference());
        existant.setPrixUnitaire(p.getPrixUnitaire());
        existant.setPrixAchat(p.getPrixAchat());
        existant.setStock(p.getStock());
        existant.setCategorie(p.getCategorie());
        existant.setStatutCode(p.getStatutCode());
        return repo.save(existant);
    }

    public void supprimer(Long id) {
        if (!repo.existsById(id)) {
            throw introuvable(id);
        }
        repo.deleteById(id);
    }

    public Produit decrementerStock(Long id, int qte) {
        if (qte <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La quantite doit etre positive");
        }
        Produit p = trouver(id);
        if (p.getStock() < qte) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Stock insuffisant (" + p.getStock() + " restant)");
        }
        p.setStock(p.getStock() - qte);
        return repo.save(p);
    }

    @Transactional(readOnly = true)
    public List<Produit> chercher(String categorie, String motCle) {
        return repo.findAll().stream()
                .filter(p -> categorie == null || categorie.equals(p.getCategorie()))
                .filter(p -> motCle == null
                        || (p.getNomProduit() != null
                        && p.getNomProduit().toLowerCase().contains(motCle.toLowerCase())))
                .toList();
    }

    private ResponseStatusException introuvable(Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit " + id + " introuvable");
    }
}

package fr.ynov.catalogue.service;

import fr.ynov.catalogue.dto.PageResponse;
import fr.ynov.catalogue.dto.ProduitRequest;
import fr.ynov.catalogue.dto.ProduitResponse;
import fr.ynov.catalogue.dto.ProduitSearchRequest;
import fr.ynov.catalogue.dto.StatistiquesResponse;
import fr.ynov.catalogue.exception.ProduitNotFoundException;
import fr.ynov.catalogue.exception.ReferenceDejaUtiliseeException;
import fr.ynov.catalogue.exception.StockInsuffisantException;
import fr.ynov.catalogue.mapper.ProduitMapper;
import fr.ynov.catalogue.model.Produit;
import fr.ynov.catalogue.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ProduitService {

    @Autowired
    ProduitRepository repo;

    @Autowired
    ProduitMapper mapper;

    @Transactional(readOnly = true)
    public PageResponse<ProduitResponse> tous(Pageable pageable) {
        return PageResponse.of(repo.findAll(pageable).map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public ProduitResponse trouver(Long id) {
        return mapper.toResponse(chargerOuErreur(id));
    }

    public ProduitResponse creer(ProduitRequest request) {
        if (repo.existsByReference(request.reference())) {
            throw new ReferenceDejaUtiliseeException(request.reference());
        }
        Produit p = mapper.toEntity(request);
        p.setDateCreation(LocalDateTime.now());
        return mapper.toResponse(repo.save(p));
    }

    public ProduitResponse modifier(Long id, ProduitRequest request) {
        Produit p = chargerOuErreur(id);
        if (repo.existsByReferenceAndIdNot(request.reference(), id)) {
            throw new ReferenceDejaUtiliseeException(request.reference());
        }
        mapper.apply(request, p);
        return mapper.toResponse(repo.save(p));
    }

    public void supprimer(Long id) {
        if (!repo.existsById(id)) {
            throw new ProduitNotFoundException(id);
        }
        repo.deleteById(id);
    }

    public ProduitResponse decrementerStock(Long id, int quantite) {
        Produit p = chargerOuErreur(id);
        if (p.getStock() < quantite) {
            throw new StockInsuffisantException(p.getStock(), quantite);
        }
        p.setStock(p.getStock() - quantite);
        return mapper.toResponse(repo.save(p));
    }

    @Transactional(readOnly = true)
    public List<ProduitResponse> chercher(ProduitSearchRequest criteres) {
        String categorie = criteres.categorie();
        String motCle = criteres.motCle();
        return repo.findAll().stream()
                .filter(p -> categorie == null || categorie.equals(p.getCategorie()))
                .filter(p -> motCle == null
                        || (p.getNomProduit() != null
                        && p.getNomProduit().toLowerCase().contains(motCle.toLowerCase())))
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StatistiquesResponse statistiques() {
        List<Produit> produits = repo.findAll();
        double valeurStock = produits.stream().mapToDouble(p -> p.getPrixUnitaire() * p.getStock()).sum();
        return new StatistiquesResponse(produits.size(), valeurStock);
    }

    private Produit chargerOuErreur(Long id) {
        return repo.findById(id).orElseThrow(() -> new ProduitNotFoundException(id));
    }
}

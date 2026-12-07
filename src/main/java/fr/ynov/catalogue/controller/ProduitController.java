package fr.ynov.catalogue.controller;

import fr.ynov.catalogue.model.Produit;
import fr.ynov.catalogue.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    @Autowired
    ProduitService service;

    @GetMapping
    public Page<Produit> getAll(@PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return service.tous(pageable);
    }

    @GetMapping("/{id}")
    public Produit getById(@PathVariable Long id) {
        return service.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produit create(@RequestBody Produit produit) {
        return service.creer(produit);
    }

    @PutMapping("/{id}")
    public Produit update(@PathVariable Long id, @RequestBody Produit produit) {
        return service.modifier(id, produit);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.supprimer(id);
    }

    @PostMapping("/search")
    public List<Produit> search(@RequestBody Map<String, String> criteres) {
        return service.chercher(criteres.get("categorie"), criteres.get("motCle"));
    }

    @PatchMapping("/{id}/stock/decrement")
    public Produit decrementerStock(@PathVariable Long id, @RequestParam int qte) {
        return service.decrementerStock(id, qte);
    }

    @GetMapping("/statistiques")
    public Map<String, Object> statistiques() {
        List<Produit> produits = service.listerTous();
        double valeurStock = produits.stream().mapToDouble(p -> p.getPrixUnitaire() * p.getStock()).sum();
        Map<String, Object> resultat = new HashMap<>();
        resultat.put("nombreProduits", produits.size());
        resultat.put("valeurStock", valeurStock);
        return resultat;
    }
}

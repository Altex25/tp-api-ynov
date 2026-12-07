package fr.ynov.catalogue.controller;

import fr.ynov.catalogue.dto.PageResponse;
import fr.ynov.catalogue.dto.ProduitRequest;
import fr.ynov.catalogue.dto.ProduitResponse;
import fr.ynov.catalogue.dto.ProduitSearchRequest;
import fr.ynov.catalogue.dto.StatistiquesResponse;
import fr.ynov.catalogue.dto.StockDecrementRequest;
import fr.ynov.catalogue.service.ProduitService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    @Autowired
    ProduitService service;

    @GetMapping
    public PageResponse<ProduitResponse> getAll(@PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return service.tous(pageable);
    }

    @GetMapping("/{id}")
    public ProduitResponse getById(@PathVariable Long id) {
        return service.trouver(id);
    }

    @PostMapping
    public ResponseEntity<ProduitResponse> create(@Valid @RequestBody ProduitRequest request) {
        ProduitResponse cree = service.creer(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(cree.id()).toUri();
        return ResponseEntity.created(location).body(cree);
    }

    @PutMapping("/{id}")
    public ProduitResponse update(@PathVariable Long id, @Valid @RequestBody ProduitRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.supprimer(id);
    }

    @PostMapping("/search")
    public List<ProduitResponse> search(@RequestBody ProduitSearchRequest criteres) {
        return service.chercher(criteres);
    }

    @PatchMapping("/{id}/stock/decrement")
    public ProduitResponse decrementerStock(@PathVariable Long id, @Valid @RequestBody StockDecrementRequest request) {
        return service.decrementerStock(id, request.quantite());
    }

    @GetMapping("/statistiques")
    public StatistiquesResponse statistiques() {
        return service.statistiques();
    }
}

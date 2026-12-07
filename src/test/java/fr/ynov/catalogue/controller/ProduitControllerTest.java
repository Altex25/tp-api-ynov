package fr.ynov.catalogue.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProduitControllerTest {

    @Autowired
    MockMvc mvc;

    private static String json(String ref) {
        return """
                {"nomProduit":"Test","reference":"%s","prixUnitaire":10,"prixAchat":5,
                 "stock":3,"categorie":"test","statutCode":1}""".formatted(ref);
    }

    @Test
    void listeEstPagineeEtNExposePasLePrixAchat() throws Exception {
        mvc.perform(get("/api/produits?size=2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.totalElements").value(5))
                .andExpect(jsonPath("$.content[0].prixAchat").doesNotExist());
    }

    @Test
    void produitInconnuRenvoie404() throws Exception {
        mvc.perform(get("/api/produits/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Produit 9999 introuvable"));
    }

    @Test
    void creationValideRenvoie201EtLocation() throws Exception {
        mvc.perform(post("/api/produits").contentType(MediaType.APPLICATION_JSON).content(json("NEW-CREATE")))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.dateCreation").exists());
    }

    @Test
    void referenceEnDoubleRenvoie409() throws Exception {
        mvc.perform(post("/api/produits").contentType(MediaType.APPLICATION_JSON).content(json("CLAVIER-01")))
                .andExpect(status().isConflict());
    }

    @Test
    void corpsInvalideRenvoie400AvecLesChampsEnErreur() throws Exception {
        mvc.perform(post("/api/produits").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nomProduit\":\"\",\"stock\":-1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.violations").isNotEmpty());
    }

    @Test
    void jsonMalFormeRenvoie400() throws Exception {
        // Volontairement invalide : construit hors de l'appel pour que l'IDE n'y applique pas la coloration JSON.
        String corpsInvalide = "{" + "oups";
        mvc.perform(post("/api/produits").contentType(MediaType.APPLICATION_JSON).content(corpsInvalide))
                .andExpect(status().isBadRequest());
    }

    @Test
    void modificationDunProduitInconnuRenvoie404() throws Exception {
        mvc.perform(put("/api/produits/9999").contentType(MediaType.APPLICATION_JSON).content(json("X-1")))
                .andExpect(status().isNotFound());
    }

    @Test
    void decrementAuDelaDuStockRenvoie409() throws Exception {
        mvc.perform(patch("/api/produits/4/stock/decrement").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantite\":1000}"))
                .andExpect(status().isConflict());
    }

    @Test
    void decrementNegatifRenvoie400() throws Exception {
        mvc.perform(patch("/api/produits/4/stock/decrement").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantite\":-2}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rechercheSansCriteresNePlantePas() throws Exception {
        mvc.perform(post("/api/produits/search").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isOk());
    }

    @Test
    void suppressionDunProduitInconnuRenvoie404() throws Exception {
        mvc.perform(delete("/api/produits/9999")).andExpect(status().isNotFound());
    }
}

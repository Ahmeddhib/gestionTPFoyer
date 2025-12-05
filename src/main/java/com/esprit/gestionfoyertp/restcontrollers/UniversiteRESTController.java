package com.esprit.gestionfoyertp.restcontrollers;

import com.esprit.gestionfoyertp.entities.Universite;
import com.esprit.gestionfoyertp.services.UniversiteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Universite Management")
@RestController
@AllArgsConstructor
@RequestMapping("/universite")
public class UniversiteRESTController {

    @Autowired
    UniversiteService universiteService;


    @Operation(summary = "Get Universite by id")
    @RequestMapping(value = "/{idUniversite}", method = RequestMethod.GET)
    public Universite getUniversite(@PathVariable("idUniversite") Long idUniversite) {
        return universiteService.getUniversite(idUniversite);
    }

    @Operation(summary = "Get all Universites")
    @RequestMapping(value = "/alluniversites", method = RequestMethod.GET)
    public List<Universite> getAllUniversites() {
        return universiteService.getAllUniversite();
    }

    @Operation(summary = "Add Universite")
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public Universite addUniversite(@RequestBody Universite universite) {
        return universiteService.addUniversite(universite);
    }

    @Operation(summary = "Delete Universite by id")
    @RequestMapping(value = "/{idUniversite}", method = RequestMethod.DELETE)
    public void deleteUniversite(@PathVariable("idUniversite") Long idUniversite) {
        universiteService.deleteUniversiteById(idUniversite);
    }

    @Operation(summary = "Update Universite")
    @RequestMapping(value = "/{idUniversite}", method = RequestMethod.PUT)
    public Universite updateUniversite(@PathVariable("idUniversite") Long idUniversite, @RequestBody Universite universite) {
        universite.setIdUniversite(idUniversite);
        return universiteService.updateUniversite(universite);
    }


    @Operation(summary = "Affecter Foyer a Universite par id")
    @RequestMapping(value = "/affecterFoyerAUniversite/{idUniversite}/{idFoyer}", method = RequestMethod.PUT)
    public Universite AffecterFoyerAUniversite(@PathVariable Long idUniversite,@PathVariable Long idFoyer) {
        return universiteService.affecterFoyerAUniversite(idUniversite,idFoyer);
    }

    @Operation(summary = "Affecter  Foyer a Universite par nom")
    @RequestMapping(value = "/affecterFoyerAUniversiteParNom/{nomUniversite}/{idFoyer}", method = RequestMethod.PUT)
    public Universite affecterFoyerAUniversiteParNom(@PathVariable String nomUniversite,@PathVariable Long idFoyer) {
        return universiteService.affecterFoyerAUniversiteParNom(nomUniversite,idFoyer);
    }

    @Operation(summary = " Desaffecter Foyer a Universite par id ")
    @RequestMapping(value = "/desaffecterFoyerAUniversite/{idUniversite}", method = RequestMethod.PUT)
    public Universite desaffecterFoyerAUniversite(@PathVariable Long idUniversite) {
        return universiteService.desaffecterFoyerAUniversite(idUniversite);
    }

}
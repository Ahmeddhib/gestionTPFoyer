package com.esprit.gestionfoyertp.restcontrollers;

import com.esprit.gestionfoyertp.entities.Foyer;
import com.esprit.gestionfoyertp.services.FoyerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Foyer Management")
@RestController
@AllArgsConstructor
public class FoyerRESTController {

    @Autowired
    FoyerService foyerService;

    @Operation(summary = "Get foyer by id")
    @RequestMapping(value = "/foyer/getfoyer/{idFoyer}", method = RequestMethod.GET)
    public Foyer getFoyer(@PathVariable("idFoyer") Long idFoyer) {
        return foyerService.getFoyer(idFoyer);
    }

    @Operation(summary = "Get all foys")
    @RequestMapping(value = "/foyer/allfoyers", method = RequestMethod.GET)
    public List<Foyer> getAllFoyers() {
        return foyerService.getAllFoyers();
    }

    @Operation(summary = "Add foyer")
    @RequestMapping(value = "/foyer/add", method = RequestMethod.POST)
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @Operation(summary = "Delete foyer by id")
    @RequestMapping(value = "/foyer/delete/{idFoyer}", method = RequestMethod.DELETE)
    public void deleteFoyer(@PathVariable("idFoyer") Long idFoyer) {
        foyerService.deleteFoyerById(idFoyer);
    }

    @Operation(summary = "Update foyer")
    @RequestMapping(value = "/foyer/update/{idFoyer}", method = RequestMethod.PUT)
    public Foyer updateFoyer(@PathVariable("idFoyer") Long idFoyer, @RequestBody Foyer foyer) {
        foyer.setIdFoyer(idFoyer);
        return foyerService.updateFoyer(foyer);
    }

    @Operation(summary = "Ajouter foyer et affecter a universite")
    @RequestMapping(value = "/foyer/add/{idUniversite}", method = RequestMethod.POST)
    public Foyer ajouterFoyerEtAffecterAUniversite(@RequestBody Foyer foyer, @PathVariable long idUniversite) {
        return foyerService.ajouterFoyerEtAffecterAUniversite(foyer, idUniversite);
    }
}

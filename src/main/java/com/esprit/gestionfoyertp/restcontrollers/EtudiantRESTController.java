package com.esprit.gestionfoyertp.restcontrollers;

import com.esprit.gestionfoyertp.entities.Etudiant;
import com.esprit.gestionfoyertp.services.EtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="Etudiant Management")
@RestController
@AllArgsConstructor
public class EtudiantRESTController {

    @Autowired
    EtudiantService etudiantService;


    @Operation(summary = "Get Etudiant by Id")
    @RequestMapping(value = "/etudiant/{idEtudiant}", method = RequestMethod.GET)
    public Etudiant getEtudiant(@PathVariable("idEtudiant") Long idEtudiant) {
        return etudiantService.getEtudiant(idEtudiant);
    }

    @Operation(summary = "Get All Etudiants")
    @RequestMapping(value = "/etudiant/alletudiant", method = RequestMethod.GET)
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getAllEtudiants();
    }

    @Operation(summary = "Add Etudiant")
    @RequestMapping(value = "/etudiant/add", method = RequestMethod.POST)
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    @Operation(summary = "Delete Etudiant by Id")
    @RequestMapping(value = "/etudiant/delete/{idEtudiant}", method = RequestMethod.DELETE)
    public void deleteEtudiant(@PathVariable("idEtudiant") Long idEtudiant) {
        etudiantService.deleteEtudiantById(idEtudiant);
    }

    @Operation(summary = "Update Etudiant")
    @RequestMapping(value = "/etudiant/{idEtudiant}", method = RequestMethod.PUT)
    public Etudiant updateEtudiant(@PathVariable("idEtudiant") Long idEtudiant, @RequestBody Etudiant etudiant) {
        etudiant.setIdEtudiant(idEtudiant);
        return etudiantService.updateEtudiant(etudiant);
    }
}

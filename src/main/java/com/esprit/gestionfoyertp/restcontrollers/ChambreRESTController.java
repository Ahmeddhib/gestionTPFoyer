package com.esprit.gestionfoyertp.restcontrollers;



import com.esprit.gestionfoyertp.entities.Bloc;
import com.esprit.gestionfoyertp.entities.Chambre;
import com.esprit.gestionfoyertp.entities.TypeChambre;
import com.esprit.gestionfoyertp.services.BlocService;
import com.esprit.gestionfoyertp.services.ChambreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Chambre Management")
@RestController
@RequestMapping("/chambre")
public class ChambreRESTController {

    @Autowired
    private ChambreService chambreService;

    @Autowired
    private BlocService blocService;

    @Operation(summary = "get all chambres")
    @RequestMapping(value = "/getAllChambres",method = RequestMethod.GET)
    public List<Chambre> getAllChambres() {
        return chambreService.getAllChambres();
    }

    @Operation(summary = "get chambres by ID")
    @RequestMapping(value = "/getChambreById/{idChambre}",method = RequestMethod.GET)
    public Chambre getChambreById(@PathVariable("idChambre") Long idChambre) {
        return chambreService.getChambreById(idChambre);
    }

    @Operation(summary = "add a new chambre")
    @RequestMapping(value = "/addChambre" , method = RequestMethod.POST)
    public Chambre addChambre (@RequestBody Chambre chambre){
        return chambreService.addChambre(chambre);
    }

    @Operation(summary = "delete a chambre by its ID")
    @RequestMapping(value = "/deleteChambre/{idChambre}" , method = RequestMethod.DELETE)
    public void deleteChambreById(@PathVariable("idChambre") Long idChambre){
        chambreService.deleteChambreById(idChambre);
    }

    @Operation(summary = "update a chambre by its ID")
    @RequestMapping(value = "/updateChambre/{idChambre}" , method = RequestMethod.PUT)
    public Chambre updateChambre(@PathVariable("idChambre") Long idChambre, @RequestBody Chambre chambre){
        chambre.setIdChambre(idChambre);
        return chambreService.updateChambre(chambre);
    }

    @Operation(summary = "Get chambres par nom université")
    @RequestMapping(value = "/universite/{nomUniversite}", method = RequestMethod.GET)
    public List<Chambre> getChambresParNomUniversite(@PathVariable String nomUniversite) {
        return chambreService.getChambresParNomUniversite(nomUniversite);
    }

    @Operation(summary = "Get chambres par bloc et type")
    @RequestMapping(value = "/bloc/{idBloc}/type/{typeC}", method = RequestMethod.GET)
    public List<Chambre> getChambresParBlocEtType(@PathVariable long idBloc, @PathVariable TypeChambre typeC) {
        return chambreService.getChambresParBlocEtType(idBloc, typeC);
    }

    @Operation(summary = "Get chambres non réservées par nom université et type chambre")
    @GetMapping("/non-reservees")
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(@RequestParam String nomUniversite, @RequestParam TypeChambre type) {
        return chambreService.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }



}

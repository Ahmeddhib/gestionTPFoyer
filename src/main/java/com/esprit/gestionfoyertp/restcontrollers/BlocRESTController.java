package com.esprit.gestionfoyertp.restcontrollers;

import com.esprit.gestionfoyertp.entities.Bloc;
import com.esprit.gestionfoyertp.entities.Foyer;
import com.esprit.gestionfoyertp.services.BlocService;
import com.esprit.gestionfoyertp.services.FoyerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Bloc Management")
@RestController
@RequestMapping("/bloc")
@AllArgsConstructor
public class BlocRESTController {

    @Autowired
    BlocService blocService;
    private final FoyerService foyerService;

    @Operation(summary = "Get all blocs")
    @GetMapping("/getAll")
    public List<Bloc> getAll() {
        return blocService.getAllBlocs();
    }

    @Operation(summary = "Get bloc by id")
    @GetMapping("/getById/{idBloc}")
    public Bloc getBlocById(@PathVariable int idBloc) {
        return blocService.getBlocById(idBloc);
    }

    @Operation(summary = "Add bloc with foyer")
    @PostMapping("/add")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        if (bloc.getFoyer() != null && bloc.getFoyer().getIdFoyer() != 0) {
            Long foyerId = bloc.getFoyer().getIdFoyer();
            return blocService.addBlocWithFoyer(bloc, foyerId);
        }


        return blocService.addBloc(bloc);
    }

    @Operation(summary = "Delete bloc by id")
    @DeleteMapping("/delete/{idBloc}")
    public void deleteBloc(@PathVariable int idBloc) {
        blocService.deleteBlocById(idBloc);
    }

    @Operation(summary = "Update bloc by id")
    @RequestMapping(value = "/updateBloc/{idBloc}", method = RequestMethod.PUT)
    public Bloc updateBloc(@PathVariable int idBloc, @RequestBody Bloc bloc) {
        bloc.setIdBloc(idBloc);
        return blocService.updateBloc(bloc);
    }

    @Operation(summary = "Affecter des chambres a un bloc")
    @RequestMapping(value = "/{idBloc}/affecterchambres", method = RequestMethod.POST)
    public Bloc affecterChambresABloc(@PathVariable int idBloc, @RequestBody List<Long> numChambre) {
        return blocService.affecterChambresABloc(numChambre, idBloc);
    }







}
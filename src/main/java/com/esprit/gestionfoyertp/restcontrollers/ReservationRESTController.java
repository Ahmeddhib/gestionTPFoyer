package com.esprit.gestionfoyertp.restcontrollers;

import com.esprit.gestionfoyertp.entities.Reservation;
import com.esprit.gestionfoyertp.services.ReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;


@Tag(name = "Reservation Management")
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRESTController {

    @Autowired
    ReservationService reservationService;

    @Operation(summary =  "Get reservation by id")
    @RequestMapping(value = "/{idReservation}", method = RequestMethod.GET)
    public Reservation getReservation(@PathVariable("idReservation") Long idReservation) {
        return reservationService.getReservation(idReservation);
    }

    @Operation(summary = "Get all reservations")
    @RequestMapping(value = "/allreservations", method = RequestMethod.GET)
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @Operation(summary = "Add a new reservation")
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @Operation(summary = "Delete a reservation by id")
    @RequestMapping(value = "/{idReservation}", method = RequestMethod.DELETE)
    public void deleteReservation(@PathVariable("idReservation") Long idReservation) {
        reservationService.deleteReservation(idReservation);
    }

    @Operation(summary = "Update a reservation by id")
    @RequestMapping(value = "/{idReservation}", method = RequestMethod.PUT)
    public Reservation updateReservation(@PathVariable("idReservation") Long idReservation, @RequestBody Reservation reservation) {
        reservation.setIdReservation(idReservation);
        return reservationService.updateReservation(reservation);
    }

    @Operation(summary = "Ajouter une reservation par idChambre et cinEtudiant")
    @RequestMapping(value = "/ajouter/{idBloc}/{cinEtudiant}", method = RequestMethod.POST)
    public Reservation ajouterReservation(@PathVariable int idBloc, @PathVariable long cinEtudiant) {
        return reservationService.ajouterReservation(idBloc, cinEtudiant);
    }

    @Operation(summary = "Annuler une reservation par cinEtudiant")
    @RequestMapping(value = "/annuler/{cinEtudiant}", method = RequestMethod.PUT)
    public Reservation annulerReservation(@PathVariable long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }

    @Operation(summary = "Get reservations par année universitaire et nom université")
    @RequestMapping(value = "/search-keyword", method = RequestMethod.GET)
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(@RequestParam(name = "anneeUniversitaire") @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversitaire, @RequestParam(name = "nomUniversite") String nomUniversite) {
        return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversitaire, nomUniversite);
    }

}
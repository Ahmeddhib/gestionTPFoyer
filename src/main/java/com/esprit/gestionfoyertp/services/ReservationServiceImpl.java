package com.esprit.gestionfoyertp.services;


import com.esprit.gestionfoyertp.entities.*;
import com.esprit.gestionfoyertp.repositories.*;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private BlocRepository blocRepository;

    private final UniversiteRepository universiteRepository;


    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private ChambreRepository chambreRepository;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long idReservation) {
        reservationRepository.deleteById(idReservation);
    }


    @Override
    public Reservation getReservation(Long idReservation) {
        return reservationRepository.findById(idReservation).get();
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation ajouterReservation(int idBloc, long cinEtudiant) {
        Etudiant etudiant = etudiantRepository.findEtudiantByCin(cinEtudiant);

        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new RuntimeException("Bloc non trouvé avec ID: " + idBloc));

        Chambre chambreDisponible = trouverChambreDisponibleDansBloc(bloc);
        if (chambreDisponible == null) {
            throw new RuntimeException("Aucune chambre disponible dans le bloc " + bloc.getNomBloc());
        }

        if (!verifierCapaciteChambre(chambreDisponible)) {
            throw new RuntimeException("Capacité maximale de la chambre atteinte. Type: " + chambreDisponible.getTypeC());
        }

        Reservation reservation = new Reservation();

        String numReservation = genererNumReservation(chambreDisponible, bloc);
        reservation.setNumReservation(numReservation);

        reservation.setAnneeUniversitaire(new Date());
        reservation.setEstValide(true);

        List<Etudiant> etudiants = new ArrayList<>();
        etudiants.add(etudiant);
        reservation.setEtudiants(etudiants);

        reservation.setChambre(chambreDisponible);

        List<Reservation> reservationsChambre = chambreDisponible.getReservations();
        if (reservationsChambre == null) {
            reservationsChambre = new ArrayList<>();
        }
        reservationsChambre.add(reservation);
        chambreDisponible.setReservations(reservationsChambre);

        Reservation reservationSauvegardee = reservationRepository.save(reservation);
        chambreRepository.save(chambreDisponible);

        return reservationSauvegardee;
    }



    private Chambre trouverChambreDisponibleDansBloc(Bloc bloc) {
        List<Chambre> chambres = chambreRepository.findByBloc(bloc);

        for (Chambre chambre : chambres) {
            if (verifierCapaciteChambre(chambre)) {
                return chambre;
            }
        }
        return null;
    }

    private boolean verifierCapaciteChambre(Chambre chambre) {
        List<Reservation> reservations = chambre.getReservations();
        if (reservations == null) {
            return true;
        }

        long nombreReservationsValides = reservations.stream()
                .filter(Reservation::isEstValide)
                .count();

        int capaciteMax = getCapaciteMax(chambre.getTypeC());
        return nombreReservationsValides < capaciteMax;
    }

    private int getCapaciteMax(TypeChambre typeChambre) {
        switch (typeChambre) {
            case SIMPLE: return 1;
            case DOUBLE: return 2;
            case TRIPLE: return 3;
            default: return 0;
        }
    }

    private String genererNumReservation(Chambre chambre, Bloc bloc) {
        String numChambre = String.valueOf(chambre.getNumChambre());
        String nomBloc = bloc.getNomBloc().replaceAll("\\s+", "-");
        String annee = new SimpleDateFormat("yyyy").format(new Date());

        return numChambre + "-" + nomBloc + "-" + annee;
    }




    @Override
    public Reservation annulerReservation(long cinEtudiant) {
        Etudiant etudiant = etudiantRepository.findEtudiantByCin(cinEtudiant);
        List<Reservation> reservationsActives = reservationRepository.findByEtudiantsContainingAndEstValideTrue(etudiant);

        if (reservationsActives.isEmpty()) {
            throw new RuntimeException("Aucune réservation active trouvée pour l'étudiant avec CIN: " + cinEtudiant);
        }

        // Prendre la première réservation active
        Reservation reservation = reservationsActives.get(0);
        reservation.setEstValide(false);
        if (reservation.getEtudiants() != null) {
            boolean removed = reservation.getEtudiants().removeIf(etud -> etud.getCin() == cinEtudiant);
            System.out.println("Étudiant désaffecté: " + (removed ? "OUI" : "NON"));
        }
        if (reservation.getChambre() != null) {
            Chambre chambre = reservation.getChambre();
            if (chambre.getReservations() != null) {
                chambre.getReservations().removeIf(res -> res.getIdReservation() == reservation.getIdReservation());
            }
            chambreRepository.save(chambre);
            System.out.println("Chambre désaffectée - Capacité mise à jour");
            reservation.setChambre(null);
        }
        Reservation reservationAnnulee = reservationRepository.save(reservation);

        System.out.println("✅ Réservation annulée avec succès - ID: " + reservationAnnulee.getIdReservation());
        return reservationAnnulee;
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            Date anneeUniversitaire,
            String nomUniversite) {

        return reservationRepository.findByAnneeUniversitaireAndChambreBlocFoyerUniversiteNomUniversite(anneeUniversitaire, nomUniversite);
    }
}



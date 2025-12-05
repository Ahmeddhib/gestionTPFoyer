package com.esprit.gestionfoyertp.services;


import com.esprit.gestionfoyertp.entities.*;
import com.esprit.gestionfoyertp.repositories.ChambreRepository;
import com.esprit.gestionfoyertp.repositories.ReservationRepository;
import com.esprit.gestionfoyertp.repositories.UniversiteRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ChambreServiceImpl implements ChambreService {

    @Autowired
    private ChambreRepository chambreRepository;
    @Autowired
    private final UniversiteRepository universiteRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private BlocService blocRepository;

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambreById(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public Chambre getChambreById(Long idChambre) {
        return chambreRepository.findById(idChambre).get();
    }

    @Override
    public List<Chambre> getAllChambres() {
        return chambreRepository.findAll();
    }


    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite) {
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);
        if (universite.getFoyer() == null) {
            throw new RuntimeException("L'université " + nomUniversite + " n'a pas de foyer attribué");
        }
        Foyer foyer = universite.getFoyer();
        List<Chambre> chambres = new ArrayList<>();
        if (foyer.getBlocs() != null) {
            for (Bloc bloc : foyer.getBlocs()) {
                if (bloc.getChambres() != null) {
                    chambres.addAll(bloc.getChambres());
                }
            }
        }

        return chambres;
    }

    @Override
    public List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC) {
        return chambreRepository.findByBlocIdBlocAndTypeC(idBloc, typeC);
    }


    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type) {
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);
        if (universite.getFoyer() == null) {
            return new ArrayList<>();
        }
        List<Chambre> toutesChambres = chambreRepository
                .findByBlocFoyerUniversiteNomUniversiteAndTypeC(nomUniversite, type);
        int anneeActuelle = LocalDate.now().getYear();
        return toutesChambres.stream()
                .filter(chambre -> estChambreNonReserveeAvecKeywords(chambre, anneeActuelle))
                .collect(Collectors.toList());
    }

    private boolean estChambreNonReserveeAvecKeywords(Chambre chambre, int anneeActuelle) {
        List<Reservation> reservationsValides = reservationRepository.findByChambreAndEstValideTrue(chambre);
        return reservationsValides.stream()
                .noneMatch(reservation -> {
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(reservation.getAnneeUniversitaire());
                    int anneeReservation = cal.get(Calendar.YEAR);
                    return anneeReservation == anneeActuelle;
                });
    }
}


package com.esprit.gestionfoyertp.repositories;

import com.esprit.gestionfoyertp.entities.Chambre;
import com.esprit.gestionfoyertp.entities.Etudiant;
import com.esprit.gestionfoyertp.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    List<Reservation> findByEtudiantsContainingAndEstValideTrue(Etudiant etudiant);

    List<Reservation> findByAnneeUniversitaireAndChambreBlocFoyerUniversiteNomUniversite(Date anneeUniversitaire, String nomUniversite);
    List<Reservation> findByChambreAndEstValideTrue(Chambre chambre);
}
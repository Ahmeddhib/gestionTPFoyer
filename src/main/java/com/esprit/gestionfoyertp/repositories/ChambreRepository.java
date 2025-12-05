package com.esprit.gestionfoyertp.repositories;

import com.esprit.gestionfoyertp.entities.Bloc;
import com.esprit.gestionfoyertp.entities.Chambre;
import com.esprit.gestionfoyertp.entities.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre,Long> {
    List<Chambre> findByNumChambreIn(List<Long> numChambres);
    List<Chambre> findByBloc(Bloc bloc);
    List<Chambre> findByBlocIdBlocAndTypeC(long idBloc, TypeChambre typeC);
    List<Chambre> findByBlocFoyerUniversiteNomUniversiteAndTypeC(String nomUniversite, TypeChambre type);
}

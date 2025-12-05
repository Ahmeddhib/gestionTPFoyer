package com.esprit.gestionfoyertp.repositories;

import com.esprit.gestionfoyertp.entities.Bloc;
import com.esprit.gestionfoyertp.entities.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface BlocRepository extends JpaRepository<Bloc, Integer> {

    @Query("SELECT b FROM Bloc b LEFT JOIN FETCH b.chambres WHERE b.idBloc = :idBloc")
    Optional<Bloc> findByIdWithChambres(@Param("idBloc") int idBloc);


}

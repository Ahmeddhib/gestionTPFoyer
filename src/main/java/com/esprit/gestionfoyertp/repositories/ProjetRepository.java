package com.esprit.gestionfoyertp.repositories;

import com.esprit.gestionfoyertp.entities.Projet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjetRepository extends JpaRepository<Projet, Long> {
}

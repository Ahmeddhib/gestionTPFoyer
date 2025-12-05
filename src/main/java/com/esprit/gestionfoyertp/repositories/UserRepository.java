package com.esprit.gestionfoyertp.repositories;

import com.esprit.gestionfoyertp.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}

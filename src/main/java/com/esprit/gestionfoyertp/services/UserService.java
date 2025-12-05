package com.esprit.gestionfoyertp.services;

import com.esprit.gestionfoyertp.DTO.UserDTO;
import com.esprit.gestionfoyertp.entities.User;

public interface UserService {


    UserDTO findById(Long id);
    UserDTO convertToUserDTO(User user);
}

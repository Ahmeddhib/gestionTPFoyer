package com.esprit.gestionfoyertp.services;

import com.esprit.gestionfoyertp.DTO.UserDTO;
import com.esprit.gestionfoyertp.entities.User;
import com.esprit.gestionfoyertp.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {


    @Autowired
    UserRepository userRepository;




    public UserDTO findById(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        return convertToUserDTO(user);
    }

    public UserDTO convertToUserDTO(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setName(user.getName());
        userDTO.setEmail(user.getEmail());
        return userDTO;
    }


}

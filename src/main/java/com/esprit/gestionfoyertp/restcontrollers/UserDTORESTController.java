package com.esprit.gestionfoyertp.restcontrollers;

import com.esprit.gestionfoyertp.DTO.UserDTO;
import com.esprit.gestionfoyertp.entities.User;
import com.esprit.gestionfoyertp.services.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "User Management")
@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserDTORESTController {


    @Autowired
    UserService userService;

    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable Long id){

       return userService.findById(id);

    }
}

package com.esprit.gestionfoyertp.services;

import com.esprit.gestionfoyertp.DTO.ProjetDTO;

import com.esprit.gestionfoyertp.Mapper.ProjetMapper;
import com.esprit.gestionfoyertp.entities.Projet;
import com.esprit.gestionfoyertp.repositories.ProjetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProjetServiceImpl  implements ProjetService {

    private final ProjetRepository projetRepository;
    private  final ProjetMapper projetMapper;



    public ProjetDTO getProjetById(Long id) {
        Projet projet = projetRepository.findById(id).orElseThrow();
        return projetMapper.toDTO(projet);
    }





}

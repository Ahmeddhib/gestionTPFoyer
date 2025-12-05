package com.esprit.gestionfoyertp.Mapper;


import com.esprit.gestionfoyertp.DTO.ProjetDTO;
import com.esprit.gestionfoyertp.entities.Projet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjetMapper {
    @Mapping(target = "libelleProjet", source = "nom")
    ProjetDTO toDTO(Projet projet);
}

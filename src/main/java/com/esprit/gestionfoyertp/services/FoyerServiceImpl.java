package com.esprit.gestionfoyertp.services;


import com.esprit.gestionfoyertp.entities.Bloc;
import com.esprit.gestionfoyertp.entities.Foyer;
import com.esprit.gestionfoyertp.entities.Universite;
import com.esprit.gestionfoyertp.repositories.BlocRepository;
import com.esprit.gestionfoyertp.repositories.FoyerRepository;
import com.esprit.gestionfoyertp.repositories.UniversiteRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class FoyerServiceImpl implements FoyerService {

    @Autowired
    private FoyerRepository foyerRepository;

    @Autowired
    private UniversiteRepository universiteRepository;

    @Autowired
    private BlocRepository blocRepository;

    @Override
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public Foyer updateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }


    @Override
    public void deleteFoyerById(Long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }

    @Override
    public Foyer getFoyer(Long idFoyer) {
        return foyerRepository.findById(idFoyer).get();
    }

    @Override
    public List<Foyer> getAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer getFoyerById(Long idFoyer) {
        return foyerRepository.findById(idFoyer).get();
    }

//    @Override
//    @Transactional
//    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {
//        Universite universite = universiteRepository.findById(idUniversite).get();
//        if (foyer.getBlocs() != null && !foyer.getBlocs().isEmpty()) {
//            for (Bloc bloc : foyer.getBlocs()) {
//                bloc.setFoyer(foyer);
//            }
//        }
//        Foyer foyerSauvegarde = foyerRepository.save(foyer);
//        universite.setFoyer(foyerSauvegarde);
//        universiteRepository.save(universite);
//
//        return foyerSauvegarde;
//    }


    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {

        Universite universite = universiteRepository.findById(idUniversite).get();
        if (universite.getFoyer() != null) {
            throw new RuntimeException("Cette université a déjà un foyer attribué");
        }
        if (foyer.getBlocs() != null && !foyer.getBlocs().isEmpty()) {
            for (Bloc bloc : foyer.getBlocs()) {
                bloc.setFoyer(foyer);
            }
        }
        Foyer foyerSauvegarde = foyerRepository.save(foyer);
        universite.setFoyer(foyerSauvegarde);
        universiteRepository.save(universite);

        return foyerSauvegarde;
    }




}

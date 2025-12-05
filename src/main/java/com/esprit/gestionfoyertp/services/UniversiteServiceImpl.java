package com.esprit.gestionfoyertp.services;

import com.esprit.gestionfoyertp.entities.Foyer;
import com.esprit.gestionfoyertp.entities.Universite;
import com.esprit.gestionfoyertp.repositories.UniversiteRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UniversiteServiceImpl implements UniversiteService {

    @Autowired
    private UniversiteRepository universiteRepository;
    @Autowired
    private FoyerService foyerRepository;

    @Override
    public Universite addUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public Universite updateUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public void deleteUniversiteById(Long idUniversite) {
        universiteRepository.deleteById(idUniversite);
    }

    @Override
    public Universite getUniversite(Long idUniversite) {
        return universiteRepository.findById(idUniversite).get();
    }

    @Override
    public List<Universite> getAllUniversite() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite affecterFoyerAUniversite(Long idUniversite, Long idFoyer){
        Universite universite = universiteRepository.findById(idUniversite).get();
        Foyer foyer = foyerRepository.getFoyerById(idFoyer);
        universite.setFoyer(foyer);
        universiteRepository.save(universite);
        return universite;
    }

    @Override
    public Universite affecterFoyerAUniversiteParNom(String nomUniversite,long idFoyer ) {
        Universite uni = universiteRepository.findByNomUniversite(nomUniversite);
        Foyer foyer = foyerRepository.getFoyerById(idFoyer);
        if (uni.getFoyer() == null) {
            uni.setFoyer(foyer);
        }
        else {
            uni.setFoyer(foyer);
        }
        universiteRepository.save(uni);
        return uni;
    }

    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {
        Universite uni= universiteRepository.findById(idUniversite).get();
        uni.setFoyer(null);
        universiteRepository.save(uni);
        return uni;
    }

}

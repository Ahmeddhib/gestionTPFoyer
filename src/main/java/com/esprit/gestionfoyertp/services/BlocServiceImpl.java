package com.esprit.gestionfoyertp.services;


import com.esprit.gestionfoyertp.entities.Bloc;
import com.esprit.gestionfoyertp.entities.Chambre;
import com.esprit.gestionfoyertp.entities.Foyer;
import com.esprit.gestionfoyertp.repositories.BlocRepository;
import com.esprit.gestionfoyertp.repositories.ChambreRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class BlocServiceImpl implements BlocService {

    @Autowired
    private BlocRepository blocRepository;
    @Autowired
    private ChambreRepository chambreRepository;

    private FoyerService foyerService;

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void deleteBlocById(int idBloc) {
        blocRepository.deleteById(idBloc);
    }

    @Override
    public Bloc getBlocById(int id) {
        return blocRepository.findById(id).get();
    }

    @Override
    public List<Bloc> getAllBlocs() {
        return blocRepository.findAll();
    }

    @Override
    @Transactional
    public Bloc addBlocWithFoyer(Bloc bloc, Long foyerId) {
        Foyer foyer = foyerService.getFoyer(foyerId);
        if (foyer == null) {
            throw new RuntimeException("Foyer non trouvé avec ID: " + foyerId);
        }
        bloc.setFoyer(foyer);
        Bloc savedBloc = blocRepository.save(bloc);
        blocRepository.flush();
        return blocRepository.findById(savedBloc.getIdBloc()).get();
    }

//    @Override
//    @Transactional
//    public Bloc affecterChambresABloc(List<Long> numChambre, int idBloc) {
//        Bloc bloc = blocRepository.findById(idBloc).get();
//        List<Chambre> chambres = chambreRepository.findByNumChambreIn(numChambre);
//        for (Chambre chambre : chambres) {
//            chambre.setBloc(bloc);
//        }
//        chambreRepository.saveAll(chambres);
//        blocRepository.flush();
//        return blocRepository.findByIdWithChambres(idBloc)
//                .orElseThrow(() -> new RuntimeException("Erreur lors du rechargement"));
//    }


    @Override
    @Transactional
    public Bloc affecterChambresABloc(List<Long> numChambre, int idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).get();
        List<Chambre> chambres = chambreRepository.findByNumChambreIn(numChambre);
        if (chambres.isEmpty()) {
            throw new RuntimeException("Aucune chambre trouvée");
        }
        for (Chambre chambre : chambres) {
            chambre.setBloc(bloc);
        }
        chambreRepository.saveAll(chambres);
        chambreRepository.flush();
        blocRepository.flush();
        for (Chambre chambre : chambres) {
            if (!bloc.getChambres().contains(chambre)) {
                bloc.getChambres().add(chambre);
            }
        }
        return bloc;
    }

}





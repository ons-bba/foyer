package com.example.foyer.services;

import com.example.foyer.entities.Bloc;
import com.example.foyer.entities.Foyer;
import com.example.foyer.entities.Universite;
import com.example.foyer.repositories.BlocRepo;
import com.example.foyer.repositories.FoyerRepo;
import com.example.foyer.repositories.UniversiteRepo;
import jakarta.transaction.Transactional;
import jakarta.validation.OverridesAttribute;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor

public class FoyerServiceImpl implements FoyerService   {

    private final FoyerRepo foyerRepo;
    private final UniversiteRepo universiteRepo;
    private final BlocRepo blocRepo;



    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepo.findAll();
    }

    @Override
    public Foyer addFoyer(Foyer newFoyer) {return foyerRepo.save(newFoyer);}

    @Override
    public Foyer updateFoyer(Foyer f) {
        if (!foyerRepo.existsById(f.getId())) {
            throw new RuntimeException("Foyer not found with id: " + f.getId());
        }
        return foyerRepo.save(f);
    }

    @Override

    public Foyer retrieveFoyer(Long foyerID) {

        if (!foyerRepo.existsById(foyerID)) {
            throw new RuntimeException("Foyer not found with id: " + foyerID);
        }
        return foyerRepo.findById(foyerID).get();

    }

    @Override
    public void deleteFoyer(Long foyerID) {

        if (!foyerRepo.existsById(foyerID)) {
            throw new RuntimeException("Foyer not found with id: " + foyerID);
        }
         foyerRepo.deleteById(foyerID);
    }

    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {

        Foyer savedFoyer = foyerRepo.save(foyer);

        List<Bloc> blocsFoyer = foyer.getBloc();

        blocsFoyer.forEach(bloc -> {

            bloc.setFoyer2(savedFoyer);

            blocRepo.save(bloc);
        });



        if (!universiteRepo.existsById(idUniversite)) {

            throw new RuntimeException("Universite not found with id: " + idUniversite);

        }

        Universite universite = universiteRepo.findById(idUniversite).get();

        universite.setFoyer(foyer);

        universiteRepo.save(universite);

        return foyerRepo.save(foyer);
    }


}















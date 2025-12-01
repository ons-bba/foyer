package com.example.foyer.services;


import com.example.foyer.entities.Foyer;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface FoyerService {

    List<Foyer> retrieveAllFoyers();

    Foyer addFoyer( Foyer newFoyer);

    Foyer updateFoyer( Foyer newFoyer);

    Foyer retrieveFoyer( Long foyerID);

    void deleteFoyer( Long foyerID);

    public Foyer ajouterFoyerEtAffecterAUniversite (Foyer foyer, long idUniversite) ;


}

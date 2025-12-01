package com.example.foyer.services;

import com.example.foyer.entities.Universite;

import java.util.List;

public interface UniversiteService {


    List<Universite> retrieveAllUniversites();

    Universite addUniversite( Universite newUniversite);

    Universite updateUniversite( Universite updatedUniversite);

    Universite retrieveUniversite( Long retrievedUniversiteID);

    void deleteUniversite( Long UniversiteID);

    public Universite affecterFoyerAUniversite (long idFoyer, String nomUniversite) ;

    public Universite desaffecterFoyerAUniversite (long idUniversite) ;


}

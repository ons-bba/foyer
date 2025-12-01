package com.example.foyer.services;

import com.example.foyer.entities.Etudiant;


import java.util.List;

public interface EtudiantService {

    List<Etudiant> retrieveAllEtudiants();

    List<Etudiant> addEtudiants( List<Etudiant> newEtudiants);

    Etudiant updateEtudiant( Etudiant updatedEtudiant);

    Etudiant retrieveEtudiant( Long etudiantID);

    void deleteEtudiant( Long etudiantID);



}

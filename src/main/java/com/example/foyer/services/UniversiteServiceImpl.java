package com.example.foyer.services;

import com.example.foyer.entities.Foyer;
import com.example.foyer.entities.Universite;
import com.example.foyer.repositories.FoyerRepo;
import com.example.foyer.repositories.UniversiteRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Scanner;

@Service
@Transactional
@RequiredArgsConstructor

public class UniversiteServiceImpl implements UniversiteService {

    private final UniversiteRepo universiteRepo;
    private final FoyerRepo foyerRepo;

    @Override
    public List<Universite> retrieveAllUniversites() {
        return universiteRepo.findAll();
    }

    @Override
    public Universite addUniversite(Universite newUniversite) {
        return universiteRepo.save(newUniversite);
    }

    @Override
    public Universite updateUniversite(Universite updatedUniversite) {
        if (!universiteRepo.existsById(updatedUniversite.getId())) {
            throw new RuntimeException("Bloc not found with id: " + updatedUniversite.getId());
        }

        return universiteRepo.save(updatedUniversite);
    }

    @Override
    public Universite retrieveUniversite(Long retrievedUniversiteID) {
        if (!universiteRepo.existsById(retrievedUniversiteID)) {
            throw new RuntimeException("université not found with id: " + retrievedUniversiteID);
        }

        return universiteRepo.findById(retrievedUniversiteID).get();
    }

    @Override
    public void deleteUniversite(Long UniversiteID) {

        if (!universiteRepo.existsById(UniversiteID)) {
            throw new RuntimeException("université not found with id: " + UniversiteID);
        }

        universiteRepo.deleteById(UniversiteID);

    }

    @Override
    public Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite) {

        if ((!universiteRepo.existsByNomUniversite(nomUniversite))) {

            throw new RuntimeException("université  not found with name : " + nomUniversite);

        }

        if ((!foyerRepo.existsById(idFoyer))) {

            throw new RuntimeException("foyer  not found with id  : " + idFoyer);
        }

        Foyer foyerAffecte = foyerRepo.findById(idFoyer).get();
        Universite universiteAffecte = universiteRepo.findByNomUniversite(nomUniversite);

        universiteAffecte.setFoyer(foyerAffecte);


        return universiteRepo.save(universiteAffecte);


    }


    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {

        if ((!universiteRepo.existsById(idUniversite))) {

            throw new RuntimeException("université  not found with id : " + idUniversite);


        }


        Universite universiteDesffecte = universiteRepo.findById(idUniversite).get();

        universiteDesffecte.setFoyer(null);

        return universiteRepo.save(universiteDesffecte);


    }












 /*   @Override
    public List<Universite> retrieveAllUniversites() {
        return universiteRepo.findAll();
    }

    @Override
    public Universite addUniversites(Universite newUniversite) {
        return universiteRepo.save(newUniversite);
    }

    @Override
    public Universite updateUniversite(Universite updatedUniversite) {
        if (!universiteRepo.existsById(updatedUniversite.getId())) {
            throw new RuntimeException("Universite not found with id: " + updatedUniversite.getId());
        }
        return universiteRepo.save(updatedUniversite);

    }

    @Override
    public Universite retrieveUniversite(Long retrievedUniversiteID) {
        if (!universiteRepo.existsById(retrievedUniversiteID)) {
            throw new RuntimeException("Universite not found with id: " + retrievedUniversiteID);
        }

        return universiteRepo.findById(retrievedUniversiteID).get();
    }

    @Override
    public void deleteUniversite(Long UniversiteID) {

        if (!universiteRepo.existsById(UniversiteID)) {
            throw new RuntimeException("Universite not found with id: " + UniversiteID);
        }

        universiteRepo.deleteById(UniversiteID);


    }*/
}

package com.example.foyer.services;

import com.example.foyer.entities.Etudiant;
import com.example.foyer.repositories.EtudiantRepo;
import com.example.foyer.repositories.FoyerRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor

public class EtudiantServiceImpl implements EtudiantService {

    private final EtudiantRepo etudiantRepo;


    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepo.findAll();
    }

    @Override
    public List<Etudiant> addEtudiants(List<Etudiant> newEtudiants) {
        return etudiantRepo.saveAll(newEtudiants);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant updatedEtudiant) {

            if (!etudiantRepo.existsById(updatedEtudiant.getIdEtudiant())) {
                throw new RuntimeException("Foyer not found with id: " + updatedEtudiant.getIdEtudiant());
            }
            return etudiantRepo.save(updatedEtudiant);

    }

    @Override
    public Etudiant retrieveEtudiant(Long etudiantID) {


        if (!etudiantRepo.existsById(etudiantID)) {
            throw new RuntimeException("Foyer not found with id: " + etudiantID);
        }
        return etudiantRepo.findById(etudiantID).get();
    }

    @Override
    public void deleteEtudiant(Long etudiantID) { if (!etudiantRepo.existsById(etudiantID)) {
        throw new RuntimeException("Etudiant not found with id: " + etudiantID);
    }
        etudiantRepo.deleteById(etudiantID);

    }
}

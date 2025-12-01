package com.example.foyer.controllers;

import com.example.foyer.entities.Etudiant;
import com.example.foyer.entities.Foyer;
import com.example.foyer.services.EtudiantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequiredArgsConstructor
@RequestMapping("/Etudiant")

public class EtudiantController {
    private final EtudiantService service;

    @GetMapping
    public List<Etudiant> retrieveAllEtudiant() { return service.retrieveAllEtudiants();  }

    @PostMapping
    public List<Etudiant> createEtudiant(@RequestBody List<Etudiant> newEtudiants) { return service.addEtudiants(newEtudiants); }

    @PutMapping
    public Etudiant updateEtudiant(@RequestBody Etudiant e) {return service.updateEtudiant(e); }

    @GetMapping("/{etudiantID}")
    public Etudiant retrieveEtudiant (@PathVariable Long etudiantID) {return service.retrieveEtudiant(etudiantID); }

    @DeleteMapping("/{etudiantID}")
    public void deleteFoyer(@PathVariable  Long etudiantID) {service.deleteEtudiant(etudiantID); }








}

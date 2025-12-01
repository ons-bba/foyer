package com.example.Universite.controllers;


import com.example.foyer.entities.Universite;
import com.example.foyer.services.UniversiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Universite")

public class UniversiteController {

private final UniversiteService service;

    @GetMapping
    public List<Universite> retrieveAllUniversites() {

        return service.retrieveAllUniversites();
    }

    @PostMapping
    public Universite createUniversite(@RequestBody Universite newUniversite) { return service.addUniversite(newUniversite);}

    @PutMapping
    public Universite updateUniversite(@RequestBody Universite f) { return service.updateUniversite(f);}

    @GetMapping("/{universiteID}")
    public Universite retrieveUniversite (@PathVariable Long universiteID) {return service.retrieveUniversite(universiteID);}

    @DeleteMapping("/{universiteID}")
    public void deleteUniversite(@PathVariable  Long universiteID) {
        service.deleteUniversite(universiteID);
    }


    @PostMapping("/{idFoyer}/{nomUniversite}")
    public Universite affecterFoyerAUniversite (@PathVariable long idFoyer, @PathVariable String nomUniversite){

        return service.affecterFoyerAUniversite(idFoyer, nomUniversite);
    }


    @PostMapping("//{idUniversite}")
    public Universite desaffecterFoyerAUniversite (long idUniversite) {
        return service.desaffecterFoyerAUniversite(idUniversite);
    } ;












}



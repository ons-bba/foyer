package com.example.foyer.controllers;

import com.example.foyer.entities.Bloc;
import com.example.foyer.entities.Foyer;
import com.example.foyer.repositories.FoyerRepo;
import com.example.foyer.services.FoyerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Foyer")

public class FoyerController {

private final FoyerService service;

    @GetMapping
    public List<Foyer> retrieveAllFoyers() {
        return service.retrieveAllFoyers();
    }

    @PostMapping
    public Foyer createFoyer(@RequestBody Foyer newFoyer) { return service.addFoyer(newFoyer);}

    @PutMapping
    public Foyer updateFoyer(@RequestBody Foyer f) { return service.updateFoyer(f);}

    @GetMapping("/{foyerID}")
    public Foyer retrieveFoyer (@PathVariable Long foyerID) {return service.retrieveFoyer(foyerID);}

    @DeleteMapping("/{foyerID}")
    public void deleteFoyer(@PathVariable  Long foyerID) {
        service.deleteFoyer(foyerID);
    }


    @PutMapping("/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite ( @RequestBody Foyer foyer,@PathVariable long idUniversite) { return service.ajouterFoyerEtAffecterAUniversite(foyer, idUniversite); } ;










}



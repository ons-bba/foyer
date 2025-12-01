package com.example.foyer.controllers;


import com.example.foyer.entities.Bloc;
import com.example.foyer.entities.Chambre;
import com.example.foyer.services.BlocService;
import com.example.foyer.services.ChambreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/chambre")

public class ChambreController {

    private final ChambreService service;

    @GetMapping
    public List<Chambre> retrieveAllChambre() { return service.retrieveAllChambres(); }

    @PostMapping
    public Chambre createChambre(@RequestBody Chambre addChambre) { return service.addChambre(addChambre); }

    @PutMapping
    public Chambre updateChambre(@RequestBody Chambre updatedChambre) { return service.updateChambre(updatedChambre); }

    @GetMapping("/{chambreId}")
    public Chambre retrieveChambre (@PathVariable Long chambreId) { return service.retrieveChambre(chambreId); }








}

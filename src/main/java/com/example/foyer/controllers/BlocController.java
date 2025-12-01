package com.example.foyer.controllers;


import com.example.foyer.entities.Bloc;
import com.example.foyer.entities.Etudiant;
import com.example.foyer.services.BlocService;
import com.example.foyer.services.EtudiantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/Bloc")

public class BlocController {

    private final BlocService service;

    @GetMapping
    public List<Bloc> retrieveAllBlocs() { return service.retrieveAllBlocs(); }

    @PostMapping
    public Bloc createBloc(@RequestBody Bloc addBloc) { return service.addBlocs(addBloc); }

    @PutMapping
    public Bloc updateBloc(@RequestBody Bloc updayedBloc) { return service.updateBloc(updayedBloc); }

    @GetMapping("/{blocID}")
    public Bloc retrieveBloc (@PathVariable Long blocID) { return service.retrieveBloc(blocID); }

    @DeleteMapping("/{blocID}")
    public void deleteBloc(@PathVariable  Long blocID) { service.deleteBloc(blocID); }

    @PutMapping("/{idBloc}")
    public Bloc affecterChambresABloc(@RequestBody List<Long> numChambre, @PathVariable long idBloc) { return service.affecterChambresABloc(numChambre, idBloc); } ;



}

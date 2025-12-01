package com.example.foyer.controllers;

import com.example.foyer.entities.Reservation;
import com.example.foyer.entities.Universite;
import com.example.foyer.services.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Reservation")
public class ReservationController {

    private final ReservationService reservationService;


    @GetMapping
    public List<Reservation> retrieveAllReservations() {

        return reservationService.retrieveAllReservation();
    }


    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation f) { return reservationService.updateReservation(f);}

    @GetMapping("/{reservationID}")
    public Reservation retrieveReservation (@PathVariable String reservationID) {return reservationService.retrieveReservation(reservationID);}



}

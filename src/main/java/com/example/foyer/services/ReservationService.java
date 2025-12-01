package com.example.foyer.services;

import com.example.foyer.entities.Reservation;

import java.util.List;

public interface ReservationService {

    List<Reservation> retrieveAllReservation();
    Reservation updateReservation (Reservation res);
    Reservation retrieveReservation (String idReservation);


}

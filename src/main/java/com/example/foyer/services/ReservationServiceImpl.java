package com.example.foyer.services;

import com.example.foyer.entities.Reservation;
import com.example.foyer.repositories.ReservationRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepo repo;


    @Override
    public List<Reservation> retrieveAllReservation() {
        return repo.findAll();
    }

    @Override
    public Reservation updateReservation(Reservation res) {
        if (!repo.existsById(res.getId())) {
            throw new RuntimeException("Reservation not found with id: " + res.getId());
        }
        return repo.save(res);    }

    @Override
    public Reservation retrieveReservation(String idReservation) {
        if (!repo.existsById(idReservation)) {
            throw new RuntimeException("Reservation not found with id: " + idReservation);
        }
        return repo.findById(idReservation).get();
    }


}

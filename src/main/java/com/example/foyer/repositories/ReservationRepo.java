package com.example.foyer.repositories;

import com.example.foyer.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ReservationRepo  extends JpaRepository<Reservation, String> {
}

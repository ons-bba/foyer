package com.example.foyer.repositories;

import com.example.foyer.entities.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ChambreRepo extends JpaRepository<Chambre,Long> {

    Chambre findByNumChambre(Long numChambre);

    Boolean existsByNumChambre(Long numChambre);
}

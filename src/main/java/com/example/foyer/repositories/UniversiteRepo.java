package com.example.foyer.repositories;

import com.example.foyer.entities.Bloc;
import com.example.foyer.entities.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

@Repository

public interface UniversiteRepo extends JpaRepository<Universite, Long> {



    Universite findByNomUniversite (String name);

    Boolean existsByNomUniversite (String name);
}

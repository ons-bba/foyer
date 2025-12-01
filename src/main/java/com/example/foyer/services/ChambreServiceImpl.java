package com.example.foyer.services;

import com.example.foyer.entities.Chambre;
import com.example.foyer.repositories.ChambreRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor
public class ChambreServiceImpl implements ChambreService {


    private  final ChambreRepo  chambreRepo;
    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepo.findAll();
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepo.save(c);
    }

    @Override
    public Chambre updateChambre(Chambre c) {
        if (!chambreRepo.existsById(c.getId())) {
            throw new RuntimeException("Bloc not found with id: " + c.getId());
        }
        return chambreRepo.save(c);

    }


    @Override
    public Chambre retrieveChambre(long idChambre) {
        if (!chambreRepo.existsById(idChambre)) {
            throw new RuntimeException("Bloc not found with id: " + idChambre);
        }

        return chambreRepo.findById(idChambre).get();
    }
}

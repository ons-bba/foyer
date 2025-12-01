package com.example.foyer.services;

import com.example.foyer.entities.Bloc;
import com.example.foyer.entities.Chambre;
import com.example.foyer.entities.Etudiant;
import com.example.foyer.repositories.BlocRepo;
import com.example.foyer.repositories.ChambreRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static javax.swing.text.StyleConstants.Size;

@Service
@Transactional
@RequiredArgsConstructor

public class BlocServiceImpl  implements BlocService {

    private final BlocRepo blocRepo;
    private final ChambreRepo  chambreRepo;

    @Override
    public List<Bloc> retrieveAllBlocs() {
        return blocRepo.findAll();
    }

    @Override
    public Bloc addBlocs(Bloc newBloc) {
        return blocRepo.save(newBloc);
    }

    @Override
    public Bloc updateBloc(Bloc updatedBloc) {
        if (!blocRepo.existsById(updatedBloc.getId())) {
            throw new RuntimeException("Bloc not found with id: " + updatedBloc.getId());
        }
        return blocRepo.save(updatedBloc);

    }

    @Override
    public Bloc retrieveBloc(Long retrievedBlocID) {
        if (!blocRepo.existsById(retrievedBlocID)) {
            throw new RuntimeException("Bloc not found with id: " + retrievedBlocID);
        }

        return blocRepo.findById(retrievedBlocID).get();
    }

    @Override
    public void deleteBloc(Long BlocID) {

        if (!blocRepo.existsById(BlocID)) {
            throw new RuntimeException("Bloc not found with id: " + BlocID);
        }

        blocRepo.deleteById(BlocID);


    }

    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) {

        if (!blocRepo.existsById(idBloc)) {
            throw new RuntimeException("Bloc not found with id: " + idBloc);

        }

        Bloc blocUpdtaed = blocRepo.findById(idBloc).get();

       numChambre.forEach(chambreNumUnique-> {

           if (!chambreRepo.existsByNumChambre(chambreNumUnique)) {
               throw new RuntimeException("chambre not found with number: " + chambreNumUnique);

           }


           Chambre chambre = chambreRepo.findByNumChambre(chambreNumUnique);
           chambre.setBlocChambre(blocUpdtaed);
           chambreRepo.save(chambre);
       });
       return  blocUpdtaed;


    }









}

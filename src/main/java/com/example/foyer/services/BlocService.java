package com.example.foyer.services;

import com.example.foyer.entities.Bloc;

import java.util.List;

public interface BlocService  {


    List<Bloc> retrieveAllBlocs();

    Bloc addBlocs( Bloc newBlocs);

    Bloc updateBloc( Bloc updatedBloc);

    Bloc retrieveBloc( Long retrievedBlocID);

    void deleteBloc( Long BlocID);

    public Bloc affecterChambresABloc(List<Long> numChambre, long
            idBloc) ;


}

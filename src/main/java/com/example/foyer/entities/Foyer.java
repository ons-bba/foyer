package com.example.foyer.entities;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Entity


public class Foyer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomFoyer;
    private Long capaciteFoyer;


    @OneToOne(mappedBy = "foyer")

    Universite universite;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "foyer2")

    List<Bloc> bloc;


}

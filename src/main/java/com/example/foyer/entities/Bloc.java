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

public class Bloc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomBloc;
    private String capaciteBloc;

    @ManyToOne(cascade = CascadeType.ALL)

    private Foyer foyer2;


    @OneToMany(mappedBy = "blocChambre")
    private List<Chambre>  chambres;




}

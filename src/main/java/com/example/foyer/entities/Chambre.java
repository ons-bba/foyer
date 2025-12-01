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
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long numChambre;

    @Enumerated(EnumType.ORDINAL)
    private TypeChambre typeChambre;

    @ManyToOne(cascade = CascadeType.ALL)

    private Bloc blocChambre;


    @OneToMany(cascade = CascadeType.ALL)
    List<Reservation> reservations;





}

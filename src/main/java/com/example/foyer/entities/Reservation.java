package com.example.foyer.entities;


import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Entity



public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    private Date anneeUni;
    private Boolean estValide;



    @ManyToMany(cascade = CascadeType.ALL )
    List<Etudiant> etudiantList;



}

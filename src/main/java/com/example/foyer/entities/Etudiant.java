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


public class Etudiant {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtudiant;
    private String nomEtudiant;
    private String prenomEtudiant;
    private Long cinEtudiant;
    private String ecoleEtudiant;
    private Date naissanceEtudiant;



    @ManyToMany(cascade = CascadeType.ALL, mappedBy = "etudiantList")

    List<Reservation> reservationsEtudiant;
}

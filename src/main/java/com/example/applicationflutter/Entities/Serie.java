package com.example.applicationflutter.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class Serie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private int nbSaisons;
    private String genre;
    private int annee;
    private String imageUrl;
    private float noteMoyenne;

    public Serie(Long id, String titre, String description, int nbSaisons, String genre, int annee, String imageUrl, float noteMoyenne) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.nbSaisons = nbSaisons;
        this.genre = genre;
        this.annee = annee;
        this.imageUrl = imageUrl;
        this.noteMoyenne = noteMoyenne;
    }
//@OneToMany(mappedBy = "serie", cascade = CascadeType.ALL)
    //private List<Avis> avis;
}

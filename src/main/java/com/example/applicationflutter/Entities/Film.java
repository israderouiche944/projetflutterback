package com.example.applicationflutter.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String titre;
    private String description;
    private String genre;
    private int annee;
    private String imageUrl;
    private float noteMoyenne;

   // @OneToMany(mappedBy = "film", cascade = CascadeType.ALL)
   // private List <Avis> avis;

    public Film(int id, String titre, String description, String genre, int annee, String imageUrl, float noteMoyenne) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.genre = genre;
        this.annee = annee;
        this.imageUrl = imageUrl;
        this.noteMoyenne = noteMoyenne;
    }
}


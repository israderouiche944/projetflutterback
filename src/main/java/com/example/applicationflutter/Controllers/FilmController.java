package com.example.applicationflutter.Controllers;
import com.example.applicationflutter.Entities.Film;
import com.example.applicationflutter.Services.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/api/films")
@RestController
public class FilmController {
    @Autowired
    private  FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }
    @GetMapping("/{id}")
    public Optional<Film> getLivreByid(@PathVariable int id){
        return filmService.getLivreByid(id);
    }

    @PostMapping
    public Film addFilm(@RequestBody Film film) {
        return filmService.saveFilm(film);
    }
    @PutMapping("/{id}")
    public Film updateFilm(@PathVariable int id, @RequestBody Film filmDetails) {
        Film film = filmService.getLivreByid(id).orElseThrow();
        film.setTitre(filmDetails.getTitre());
        film.setDescription(filmDetails.getDescription());
        film.setGenre(filmDetails.getGenre());
        film.setAnnee(filmDetails.getAnnee());
        film.setImageUrl(filmDetails.getImageUrl());
        return filmService.saveFilm(film);
    }

    @DeleteMapping("/{id}")
    public void deleteFilm(@PathVariable int id) {
        filmService.deleteFilm(id);
    }
}

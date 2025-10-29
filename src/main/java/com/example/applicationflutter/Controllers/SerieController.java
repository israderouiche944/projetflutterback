package com.example.applicationflutter.Controllers;

import com.example.applicationflutter.Entities.Film;
import com.example.applicationflutter.Entities.Serie;
import com.example.applicationflutter.Services.FilmService;
import com.example.applicationflutter.Services.SerieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/series")
public class SerieController {
    @Autowired
    private SerieService serieService;

    public SerieController(SerieService serieService) {
        this.serieService = serieService;
    }

    @GetMapping
    public List<Serie> getAllSerie() {
        return serieService.getAllSerie();
    }
    @GetMapping("/{id}")
    public Optional<Serie> getSerieByid(@PathVariable int id){
        return serieService.getSerieByid(id);
    }

    @PostMapping
    public Serie addSerie(@RequestBody Serie serie) {
        return  serieService.saveSerie(serie);
    }
    @PutMapping("/{id}")
    public Serie updateSerie(@PathVariable int id, @RequestBody Serie serieDetails) {
        Serie serie = serieService.getSerieByid(id).orElseThrow();
        serie.setTitre(serieDetails.getTitre());
        serie.setDescription(serieDetails.getDescription());
        serie.setNbSaisons(serieDetails.getNbSaisons());
        serie.setGenre(serieDetails.getGenre());
        serie.setAnnee(serieDetails.getAnnee());
        serie.setImageUrl(serieDetails.getImageUrl());
        return serieService.saveSerie(serie);
    }
    @DeleteMapping("/{id}")
    public void deleteSerie(@PathVariable int id) {
        serieService.deleteSerie(id);
    }
}

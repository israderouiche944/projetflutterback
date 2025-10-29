package com.example.applicationflutter.Services;

import com.example.applicationflutter.Entities.Film;
import com.example.applicationflutter.Repositories.FilmRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class FilmService {
    @Autowired
    private FilmRepositorie filmRepositorie;
    public FilmService(FilmRepositorie filmRepositorie){
        this.filmRepositorie=filmRepositorie;
    }
    public List<Film> getAllFilms(){
        return filmRepositorie.findAll();
    }
    public Optional<Film> getLivreByid(int id){
        return filmRepositorie.findById(id);
    }

   public Film saveFilm(Film film){
        return filmRepositorie.save(film);
   }
   public void deleteFilm(int id){
       filmRepositorie.deleteById(id);
   }
}

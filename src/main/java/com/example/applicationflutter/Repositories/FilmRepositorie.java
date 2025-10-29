package com.example.applicationflutter.Repositories;

import com.example.applicationflutter.Entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmRepositorie extends JpaRepository<Film, Integer> {
}

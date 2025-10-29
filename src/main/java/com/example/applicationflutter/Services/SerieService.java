package com.example.applicationflutter.Services;

import com.example.applicationflutter.Entities.Serie;
import com.example.applicationflutter.Repositories.SerieRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class SerieService {
    @Autowired
    private SerieRepositorie serieRepositorie;
    public SerieService(SerieRepositorie serieRepositorie){
        this.serieRepositorie=serieRepositorie;
    }
    public List<Serie> getAllSerie(){
        return serieRepositorie.findAll();
    }
    public Optional<Serie> getSerieByid(int id){
        return serieRepositorie.findById(id);
    }

    public Serie saveSerie(Serie serie){
        return serieRepositorie.save(serie);
    }
    public void deleteSerie(int id){
        serieRepositorie.deleteById(id);
    }
}

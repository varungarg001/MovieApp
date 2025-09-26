package com.varun.moviesapi.service;


import com.varun.moviesapi.entity.Movie;
import com.varun.moviesapi.repo.MovieRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepo movieRepo;

    public List<Movie> allMovies(){
        return movieRepo.findAll();
    }

    public Optional<Movie> movieById(ObjectId id){
        return movieRepo.findAll().stream().filter(x -> (x.getId().equals(id))).findFirst();
    }

    public Movie movieByImbdId(String id){
        Optional<Movie> first = movieRepo.findAll().stream().filter(x -> x.getImdbId().equals(id)).findFirst();
        return first.orElse(null);
    }
}

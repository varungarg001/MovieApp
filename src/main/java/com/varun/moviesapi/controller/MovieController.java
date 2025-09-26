package com.varun.moviesapi.controller;


import com.varun.moviesapi.entity.Movie;
import com.varun.moviesapi.service.MovieService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @GetMapping
    public ResponseEntity<List<Movie>> allMovies(){
        List<Movie> allMovies = movieService.allMovies();
        if(!allMovies.isEmpty()){
            return new ResponseEntity<>(allMovies, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Movie>> getMovieById(@PathVariable ObjectId id){
        Optional<Movie> movie = movieService.movieById(id);
        if(movie.isPresent()){
            return new ResponseEntity<>(movie,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @GetMapping("/imbd/{id}")
    public ResponseEntity<Optional<Movie>> getMovieByImbd(@PathVariable String id){
        Optional<Movie> movie = movieService.movieByImbdId(id);
        if(movie.isPresent()){
            return new ResponseEntity<>(movie,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

package com.varun.moviesapi.service;

import com.varun.moviesapi.entity.Movie;
import com.varun.moviesapi.entity.Reviews;
import com.varun.moviesapi.repo.MovieRepo;
import com.varun.moviesapi.repo.ReviewRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepo reviewRepo;

    @Autowired
    private MovieRepo movieRepo;

    @Autowired
    private MovieService movieService;

    public Movie createReview(String reviewBody,String imdbId){
        Movie movie = movieService.movieByImbdId(imdbId);
        if(movie!=null){
            Reviews reviews=new Reviews(reviewBody);
            Reviews saved = reviewRepo.save(reviews);
            movie.getReviewIds().add(saved);
            movieRepo.save(movie);
            return movie;
        }

        return null;

    }
}

package com.varun.moviesapi.controller;


import com.varun.moviesapi.entity.Movie;
import com.varun.moviesapi.entity.Reviews;
import com.varun.moviesapi.service.ReviewService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/review")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/{id}")
    public ResponseEntity<Movie> createReview(@RequestBody Reviews reviews, @PathVariable String id){
        Movie created = reviewService.createReview(reviews.getBody(), id);
        if(created!=null){
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

package com.varun.moviesapi.repo;

import com.mongodb.client.MongoDatabase;
import com.varun.moviesapi.entity.Movie;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MovieRepo extends MongoRepository<Movie, ObjectId> {
}

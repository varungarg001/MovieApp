package com.varun.moviesapi.repo;

import com.varun.moviesapi.entity.Reviews;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ReviewRepo extends MongoRepository<Reviews, ObjectId> {
}

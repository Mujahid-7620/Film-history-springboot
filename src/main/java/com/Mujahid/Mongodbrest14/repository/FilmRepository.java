package com.Mujahid.Mongodbrest14.repository;

import org.springframework.stereotype.Repository;

import com.Mujahid.Mongodbrest14.model.Film;
@Repository
public interface FilmRepository extends org.springframework.data.mongodb.repository.MongoRepository<Film, Integer> {
	

}

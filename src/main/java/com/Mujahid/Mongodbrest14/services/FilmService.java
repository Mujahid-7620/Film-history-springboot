package com.Mujahid.Mongodbrest14.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Mujahid.Mongodbrest14.model.Film;
import com.Mujahid.Mongodbrest14.repository.FilmRepository;

@Service
public class FilmService {
@Autowired
private FilmRepository filmRepo;
public List<Film> getAllFilms(){
	return filmRepo.findAll();
}

}

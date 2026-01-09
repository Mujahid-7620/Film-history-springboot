package com.Mujahid.Mongodbrest14.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Mujahid.Mongodbrest14.model.Film;
import com.Mujahid.Mongodbrest14.services.FilmService;

@RestController
@RequestMapping("/film")
@CrossOrigin(origins = "*")
public class FilmController {

    private final FilmService filmService;


    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping("/all")
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }
}

package com.example.AIPractice1SpringBoot.controllers;


import com.example.AIPractice1SpringBoot.Repositories.MovieRepository;
import com.example.AIPractice1SpringBoot.ai_service.MovieDescription;
import com.example.AIPractice1SpringBoot.models.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final MovieRepository movieRepository;
    private final MovieDescription movieDescription;


    public MovieController(MovieDescription movieDescription, MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
        this.movieDescription = movieDescription;
    }

    @GetMapping
    public List<Movie> getMovies() {
        return movieRepository.findAll();
    }

    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        String description = movieDescription.generateDescription(movie);
        movie.setDescription(description);
        return movieRepository.save(movie);
    }


}

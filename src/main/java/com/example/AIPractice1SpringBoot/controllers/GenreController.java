package com.example.AIPractice1SpringBoot.controllers;

import com.example.AIPractice1SpringBoot.ai_service.GenreRecommendation;
import com.example.AIPractice1SpringBoot.models.Genre;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/recommendations")
public class GenreController {
    private final GenreRecommendation genreRecommendation;

    public GenreController(GenreRecommendation genreRecommendation) {
        this.genreRecommendation = genreRecommendation;
    }

    @GetMapping
    public String getMovieRecommendations(
            @RequestBody Genre genre
    ) {
        return genreRecommendation.recommendByGenre(genre.getGenre());
    }
}

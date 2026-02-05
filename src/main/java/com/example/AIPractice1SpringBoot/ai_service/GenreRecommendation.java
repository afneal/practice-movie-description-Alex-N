package com.example.AIPractice1SpringBoot.ai_service;

import com.example.AIPractice1SpringBoot.models.Movie;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GenreRecommendation {
    Client client = new Client();

    //make new method to pass params to get description of movies
    public String recommendByGenre(String genre) {
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        "Recommend 3 movies from the " +
                                genre + " genre.",
                        null);
        return response.text();
    }
}

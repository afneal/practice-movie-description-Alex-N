package com.example.AIPractice1SpringBoot.ai_service;

import com.example.AIPractice1SpringBoot.models.Movie;
import com.google.genai.Client;

//import ch.qos.logback.core.net.server.Client;
import com.google.genai.types.GenerateContentResponse;

import org.apache.http.HttpException;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class MovieDescription { //classes cant take parameters,
                                // only methods or constructors can

    Client client = new Client();

    //make new method to pass params to get description of movies
    public String generateDescription(Movie movie) {
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        "Write a short (max 50 words) movie description for the movie titled " +
                                movie.getTitle(),
                        null);
        return response.text();
    }
}

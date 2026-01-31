package com.example.AIPractice1SpringBoot.Repositories;

import com.example.AIPractice1SpringBoot.models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
}

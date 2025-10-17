package com.example.jdbc_demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.jdbc_demo.model.Movie;
import com.example.jdbc_demo.repository.MovieRepository;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public int addMovie(Movie movie) {
        return movieRepository.add(movie);
    }

    public void deleteMovie(int id) {
        movieRepository.deleteById(id);
    }

    public void update(Movie updatemovie, int id) {
       movieRepository.updateMovie(updatemovie, id);
    }
    
}

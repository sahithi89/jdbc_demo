package com.example.jdbc_demo.repository;

import java.util.List;

import com.example.jdbc_demo.model.Movie;

public interface MovieRepository{

    List<Movie> findAll();

    int deleteById(int id);

    int updateMovie(Movie updatemovie, int id);

    int add(Movie movie);

}

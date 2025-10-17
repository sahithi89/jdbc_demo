package com.example.jdbc_demo.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
//import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.jdbc_demo.model.Movie;
@Repository
public class Movierepo implements MovieRepository{

    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Value("${sql.movie.findAll}")
    private String findAllQuery;
    @Value("${sql.movie.insert}")
    private String insertQuery;
    @Value("${sql.movie.update}")
    private String updateQuery;
    @Value("${sql.movie.delete}")
    private String deleteQuery;

    @Override
    public List<Movie> findAll() {
        //String sql = "select * from Movie";
        return namedParameterJdbcTemplate.query(findAllQuery, (rs, rowNum) ->
        // return template.query("select * from Movie",(rs, rowNum) ->
        new Movie(
            rs.getInt("id"),
            rs.getString("title"),
            rs.getString("director")

        ));
        
    }

    @Override
    public int  deleteById(int id) {
        // return template.update("delete from Movie where id=?", id);
        //String sql = "delete from Movie where id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        return namedParameterJdbcTemplate.update(deleteQuery, params);
    }

    @Override
    public int updateMovie(Movie updatemovie, int id) {
        //return template.update("update movie set title=?, director=? where id=?",
        //updatemovie.getTitle(), updatemovie.getDirector(), id);
        //String sql = "update Movie set title = :title, director = :director where id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("title", updatemovie.getTitle())
                .addValue("director", updatemovie.getDirector())
                .addValue("id", id);
        return namedParameterJdbcTemplate.update(updateQuery, params);
    }

    @Override
    public int add(Movie movie) {
        //return template.update("insert into Movie (id, title, director) values(?,?,?)",
         //movie.getId(),movie.getTitle(), movie.getDirector());
        //String sql = "insert into Movie (id, title, director) values (:id, :title, :director)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", movie.getId())
                .addValue("title", movie.getTitle())
                .addValue("director", movie.getDirector());
        return namedParameterJdbcTemplate.update(insertQuery, params);

    }

    
}

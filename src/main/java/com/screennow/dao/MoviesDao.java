package com.screennow.dao;

import com.screennow.conexao.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MoviesDao {
    public List<Movie> findAll(){
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM movies";

        try(
            Connection connect = new ConnectionFactory().getConnection();
            PreparedStatement stmt = connect.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
        ){
            while (rs.next()) {
                Movie movie = new Movie(
                        rs.getInt("idMovie"),
                        rs.getString("name"),
                        rs.getObject("year", LocalDate.class),
                        rs.getInt("minutes"),
                        rs.getDouble("assessment")
                );

                movies.add(movie);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar os filmes.", e);
        }

        return movies;
    }
}

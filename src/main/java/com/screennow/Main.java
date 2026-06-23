package com.screennow;

import com.screennow.dao.MoviesDao;
import com.screennow.dao.Movie;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        MoviesDao dao = new MoviesDao();

        List<Movie> movies = dao.findAll();

        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}

package com.screennow.dao;
import java.time.LocalDate;

public class Movie {
    private int idMovie;
    private String name;
    private LocalDate year;
    private int minutes;
    private double assessment;

    public Movie(int idMovie, String name, LocalDate year, int minutes, double assessment) {
        this.idMovie = idMovie;
        this.name = name;
        this.year = year;
        this.minutes = minutes;
        this.assessment = assessment;
    }

    @Override
    public String toString() {
        return """
                Filme: %s
                Data de lançamento: %s
                Tempo de filme: %d minutos
                Avaliação: %.1f
                """.formatted(name, year, minutes, assessment);
    }
}

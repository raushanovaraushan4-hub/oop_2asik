package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Cinema {
    private String cinemaName;
    private List<Movie> movies; // Пул данных

    public Cinema(String cinemaName) {
        this.cinemaName = cinemaName;
        this.movies = new ArrayList<>();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }


    public Movie findMovieByName(String title) {
        return movies.stream()
                .filter(m -> m.getName().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }


    public List<Movie> filterLongMovies(int minLength) {
        return movies.stream()
                .filter(m -> m.getLength() > minLength)
                .collect(Collectors.toList());
    }


    public void sortMoviesByLength() {
        movies.sort(Comparator.comparingInt(Movie::getLength));
    }

    public void showCatalog() {
        System.out.println("--- Catalog of " + cinemaName + " ---");
        movies.forEach(System.out::println);
    }
}

package org.example;

import java.util.Objects;

public class Movie {
    private String name;
    private int length;

    public Movie(String name, int length) {
        this.name = name;
        this.length = length;
    }


    public String getName() { return name; }
    public int getLength() { return length; }

    @Override
    public String toString() {
        return "Movie{name='" + name + "', length=" + length + " min}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return length == movie.length && Objects.equals(name, movie.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, length);
    }
}
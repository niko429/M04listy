package com.napertyhryhorenko.m04listazadania.model;

import java.io.Serializable;
import java.util.Objects;

public class Movie implements Serializable {

    private final long id;
    private String title;
    private String director;
    private int releaseYear;
    private double rating;
    private boolean watched;

    public Movie(long id, String title, String director, int releaseYear, double rating, boolean watched) {
        this.id = id;
        setTitle(title);
        this.director = director;
        this.releaseYear = releaseYear;
        setRating(rating);
        this.watched = watched;
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Tytuł filmu nie może być pusty!");
        }
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (rating <= 0) {
            throw new IllegalArgumentException("Ocena musi być większa od 0!");
        }
        this.rating = rating;
    }

    public boolean isWatched() {
        return watched;
    }

    public void setWatched(boolean watched) {
        this.watched = watched;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return id == movie.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", director='" + director + '\'' +
                ", releaseYear=" + releaseYear +
                ", rating=" + rating +
                ", watched=" + watched +
                '}';
    }
}
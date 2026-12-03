package com.napertyhryhorenko.m04listazadania.model;

import java.io.Serializable;

public class Movie implements Serializable {

    private final long id;
    private String title;
    private String director;
    private int releaseYear;
    private double rating;
    private boolean watched;

    // Konstruktor
    public Movie(long id, String title, String director, int releaseYear, double rating, boolean watched) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.watched = watched;
    }

    // Jedna metoda z logiką (wymagana w zadaniu)
    public boolean isRecommended() {
        return rating >= 7.5;
    }

    public long getId() {
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
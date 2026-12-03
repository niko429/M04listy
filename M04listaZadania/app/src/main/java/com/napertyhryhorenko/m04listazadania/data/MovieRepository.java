package com.napertyhryhorenko.m04listazadania.data;

import com.napertyhryhorenko.m04listazadania.model.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MovieRepository {

    private static MovieRepository instance;
    private final List<Movie> movies = new ArrayList<>();
    private long nextId = 1;

    private MovieRepository() {
        add(new Movie(nextId++, "Incepcja", "Christopher Nolan", 2010, 8.8, true));
        add(new Movie(nextId++, "Interstellar", "Christopher Nolan", 2014, 8.7, true));
        add(new Movie(nextId++, "Matrix", "Lana Wachowski", 1999, 8.7, true));
        add(new Movie(nextId++, "Diuna", "Denis Villeneuve", 2021, 8.0, false));
        add(new Movie(nextId++, "Blade Runner 2049", "Denis Villeneuve", 2017, 8.0, false));

        for (int i = 6; i <= 100; i++) {
            add(new Movie(nextId++, "Film testowy #" + i, "Reżyser #" + i, 2000 + (i % 25), 5.0 + (i % 5), i % 2 == 0));
        }
    }

    public static synchronized MovieRepository getInstance() {
        if (instance == null) {
            instance = new MovieRepository();
        }
        return instance;
    }

    public long generateNextId() {
        return nextId++;
    }

    public List<Movie> getAll() {
        return new ArrayList<>(movies);
    }

    public Movie getById(long id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    public void add(Movie movie) {
        if (movie != null) {
            movies.add(movie);
        }
    }

    public void add(int index, Movie movie) {
        if (movie != null) {
            if (index >= 0 && index <= movies.size()) {
                movies.add(index, movie);
            } else {
                movies.add(movie);
            }
        }
    }

    public boolean remove(long id) {
        Movie toRemove = getById(id);
        if (toRemove != null) {
            return movies.remove(toRemove);
        }
        return false;
    }

    public boolean update(Movie updatedMovie) {
        if (updatedMovie == null) return false;
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId() == updatedMovie.getId()) {
                movies.set(i, updatedMovie);
                return true;
            }
        }
        return false;
    }

    public List<Movie> search(String query) {
        List<Movie> result = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return getAll();
        }
        String lowerQuery = query.toLowerCase(Locale.ROOT).trim();
        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase(Locale.ROOT).contains(lowerQuery)) {
                result.add(movie);
            }
        }
        return result;
    }
}
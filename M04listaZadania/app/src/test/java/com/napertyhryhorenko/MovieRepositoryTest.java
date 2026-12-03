package com.napertyhryhorenko;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.napertyhryhorenko.m04listazadania.data.MovieRepository;
import com.napertyhryhorenko.m04listazadania.model.Movie;

import org.junit.Test;

public class MovieRepositoryTest {

    @Test
    public void add_increasesGetAllSize() {
        MovieRepository repo = MovieRepository.getInstance();
        int initialSize = repo.getAll().size();

        long newId = repo.generateNextId();
        Movie newMovie = new Movie(newId, "Test JUnit", "Reżyser Testowy", 2024, 8.0, true);
        repo.add(newMovie);

        assertEquals(initialSize + 1, repo.getAll().size());

        // Sprzątanie po teście, aby nie zaburzać stanu Singletona dla innych testów
        repo.remove(newId);
    }

    @Test
    public void remove_nonExistentId_returnsFalse() {
        MovieRepository repo = MovieRepository.getInstance();
        boolean result = repo.remove(-99999L);
        assertFalse(result);
    }

    @Test
    public void remove_existingId_returnsTrue() {
        MovieRepository repo = MovieRepository.getInstance();
        long newId = repo.generateNextId();
        repo.add(new Movie(newId, "Do usunięcia", "Reżyser", 2024, 7.5, false));

        boolean result = repo.remove(newId);
        assertTrue(result);
    }
}
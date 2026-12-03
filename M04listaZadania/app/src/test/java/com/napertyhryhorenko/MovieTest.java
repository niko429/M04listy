package com.napertyhryhorenko;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import com.napertyhryhorenko.m04listazadania.model.Movie;

import org.junit.Test;

public class MovieTest {

    @Test
    public void isRecommended_highRating_returnsTrue() {
        Movie m = new Movie(1, "Incepcja", "Christopher Nolan", 2010, 8.5, true);
        assertTrue(m.isRecommended());
    }

    @Test
    public void isRecommended_lowRating_returnsFalse() {
        Movie m = new Movie(2, "Średni film", "Jan Kowalski", 2020, 6.0, false);
        assertFalse(m.isRecommended());
    }

    @Test
    public void setRating_negativeValue_throwsException() {
        Movie m = new Movie(1, "Incepcja", "Christopher Nolan", 2010, 8.5, true);
        assertThrows(IllegalArgumentException.class, () -> m.setRating(-1));
    }

    @Test
    public void setTitle_emptyString_throwsException() {
        Movie m = new Movie(1, "Incepcja", "Christopher Nolan", 2010, 8.5, true);
        assertThrows(IllegalArgumentException.class, () -> m.setTitle(""));
    }
}
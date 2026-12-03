package com.napertyhryhorenko.m04listazadania;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.napertyhryhorenko.m04listazadania.data.MovieRepository;
import com.napertyhryhorenko.m04listazadania.model.Movie;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Movie testMovie = new Movie(99, "Incepcja", "Christopher Nolan", 2010, 8.8, true);
        try {
            testMovie.setRating(0);
        } catch (IllegalArgumentException e) {
            Log.e("WALIDACJA", "Złapano błąd oceny: " + e.getMessage());
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        try {
            testMovie.setTitle("");
        } catch (IllegalArgumentException e) {
            Log.e("WALIDACJA", "Złapano błąd tytułu: " + e.getMessage());
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        MovieRepository repo = MovieRepository.getInstance();

        Log.d("REPO_TEST", "1. Początkowa lista (" + repo.getAll().size() + "): " + repo.getAll());
        Log.d("REPO_TEST", "2. Film o ID=2: " + repo.getById(2));
        Movie newMovie = new Movie(6, "Oppenheimer", "Christopher Nolan", 2023, 8.4, false);
        repo.add(newMovie);
        Log.d("REPO_TEST", "3. Po dodaniu (rozmiar=" + repo.getAll().size() + "): " + repo.getById(6));
        Movie updatedMovie = new Movie(6, "Oppenheimer (Edycja Specjalna)", "Christopher Nolan", 2023, 9.0, true);
        repo.update(updatedMovie);
        Log.d("REPO_TEST", "4. Po aktualizacji ID=6: " + repo.getById(6));
        Log.d("REPO_TEST", "5. Wyszukiwanie 'in': " + repo.search("in"));
        repo.remove(1);
        Log.d("REPO_TEST", "6. Po usunięciu ID=1 (rozmiar=" + repo.getAll().size() + "): " + repo.getAll());
    }
}
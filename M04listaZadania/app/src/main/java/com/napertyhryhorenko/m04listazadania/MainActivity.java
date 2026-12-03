package com.napertyhryhorenko.m04listazadania;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.napertyhryhorenko.m04listazadania.data.MovieRepository;
import com.napertyhryhorenko.m04listazadania.model.Movie;
import com.napertyhryhorenko.m04listazadania.ui.MovieAdapter;

public class MainActivity extends AppCompatActivity implements MovieAdapter.OnMovieClickListener {

    private MovieRepository repository;
    private MovieAdapter adapter;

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

        repository = MovieRepository.getInstance();
        adapter = new MovieAdapter(this);

        RecyclerView recycler = findViewById(R.id.recycler_movies);
        recycler.setAdapter(adapter);
        adapter.setMovies(repository.getAll());
    }

    @Override
    public void onMovieClick(Movie movie) {
        // CELOWY TEST ZADANIA 6: usunięcie rekordu z repozytorium przed otwarciem szczegółów
        // (Po przetestowaniu zakomentuj lub usuń poniższą linijkę, aby kliknięcie normalnie otwierało ekran!)
        repository.remove(movie.getId());

        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_MOVIE_ID, movie.getId());
        startActivity(intent);
    }

    @Override
    public void onMovieLongClick(Movie movie) {
        Toast.makeText(this, "Przytrzymano: " + movie.getTitle(), Toast.LENGTH_SHORT).show();
    }
}
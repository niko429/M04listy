package com.napertyhryhorenko.m04listazadania;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;
import com.napertyhryhorenko.m04listazadania.data.MovieRepository;
import com.napertyhryhorenko.m04listazadania.model.Movie;
import com.napertyhryhorenko.m04listazadania.ui.MovieAdapter;

public class MainActivity extends AppCompatActivity implements MovieAdapter.OnMovieClickListener {

    private MovieRepository repository;
    private MovieAdapter adapter;
    private RecyclerView recycler;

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

        recycler = findViewById(R.id.recycler_movies);
        recycler.setAdapter(adapter);
        adapter.setMovies(repository.getAll());
    }

    @Override
    public void onMovieClick(Movie movie) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_MOVIE_ID, movie.getId());
        startActivity(intent);
    }

    @Override
    public void onMovieLongClick(Movie movie, int position) {
        new AlertDialog.Builder(this)
                .setTitle("Usuń film")
                .setMessage("Czy na pewno chcesz usunąć „" + movie.getTitle() + "”?")
                .setPositiveButton("Usuń", (dialog, which) -> {
                    // 1. Usunięcie z repozytorium i adaptera
                    repository.remove(movie.getId());
                    adapter.removeAt(position);

                    // 2. Snackbar z akcją „Cofnij” przywracającą na tę samą pozycję
                    Snackbar.make(recycler, "Usunięto: " + movie.getTitle(), Snackbar.LENGTH_LONG)
                            .setAction("Cofnij", v -> {
                                repository.add(position, movie);
                                adapter.insertAt(position, movie);
                                recycler.scrollToPosition(position);
                            })
                            .show();
                })
                .setNegativeButton("Anuluj", null)
                .show();
    }
}
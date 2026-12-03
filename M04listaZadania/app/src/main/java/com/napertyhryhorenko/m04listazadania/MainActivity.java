package com.napertyhryhorenko.m04listazadania;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.napertyhryhorenko.m04listazadania.data.MovieRepository;
import com.napertyhryhorenko.m04listazadania.model.Movie;
import com.napertyhryhorenko.m04listazadania.ui.MovieAdapter;

public class MainActivity extends AppCompatActivity implements MovieAdapter.OnMovieClickListener {

    private MovieRepository repository;
    private MovieAdapter adapter;
    private RecyclerView recycler;

    private final ActivityResultLauncher<Intent> addMovieLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Movie newMovie = (Movie) result.getData().getSerializableExtra(AddMovieActivity.EXTRA_NEW_MOVIE);
                    if (newMovie != null) {
                        repository.add(0, newMovie);
                        adapter.addMovie(newMovie);
                        recycler.scrollToPosition(0);
                        Snackbar.make(recycler, "Dodano film: " + newMovie.getTitle(), Snackbar.LENGTH_SHORT).show();
                    }
                }
            }
    );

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
        recycler.setLayoutManager(new GridLayoutManager(this, 2));
        recycler.setAdapter(adapter);
        adapter.setMovies(repository.getAll());

        FloatingActionButton fabAdd = findViewById(R.id.fab_add_movie);
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddMovieActivity.class);
            addMovieLauncher.launch(intent);
        });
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
                    repository.remove(movie.getId());
                    adapter.removeAt(position);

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
package com.napertyhryhorenko.m04listazadania;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.napertyhryhorenko.m04listazadania.data.MovieRepository;
import com.napertyhryhorenko.m04listazadania.model.Movie;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_MOVIE_ID = "com.napertyhryhorenko.m04listazadania.MOVIE_ID";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        long movieId = getIntent().getLongExtra(EXTRA_MOVIE_ID, -1);
        Movie movie = MovieRepository.getInstance().getById(movieId);

        // Obrona przed null: jeśli rekord nie istnieje, pokaż komunikat i zamknij ekran
        if (movie == null) {
            Toast.makeText(this, "Nie znaleziono filmu (rekord został usunięty)!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView textTitle = findViewById(R.id.text_detail_title);
        TextView textDirector = findViewById(R.id.text_detail_director);
        TextView textYear = findViewById(R.id.text_detail_year);
        TextView textRating = findViewById(R.id.text_detail_rating);
        TextView textWatched = findViewById(R.id.text_detail_watched);

        textTitle.setText(movie.getTitle());
        textDirector.setText("Reżyser: " + movie.getDirector());
        textYear.setText("Rok produkcji: " + movie.getReleaseYear());
        textRating.setText("Ocena: " + movie.getRating() + "/10");
        textWatched.setText("Status: " + (movie.isWatched() ? "Obejrzany" : "Do obejrzenia"));
    }
}
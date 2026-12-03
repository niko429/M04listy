package com.napertyhryhorenko.m04listazadania;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.napertyhryhorenko.m04listazadania.data.MovieRepository;
import com.napertyhryhorenko.m04listazadania.model.Movie;

public class AddMovieActivity extends AppCompatActivity {

    public static final String EXTRA_NEW_MOVIE = "com.napertyhryhorenko.m04listazadania.NEW_MOVIE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_movie);

        EditText editTitle = findViewById(R.id.edit_movie_title);
        EditText editDirector = findViewById(R.id.edit_movie_director);
        EditText editYear = findViewById(R.id.edit_movie_year);
        EditText editRating = findViewById(R.id.edit_movie_rating);
        CheckBox checkWatched = findViewById(R.id.check_movie_watched);
        Button btnSave = findViewById(R.id.btn_save_movie);

        btnSave.setOnClickListener(v -> {
            try {
                String title = editTitle.getText().toString();
                String director = editDirector.getText().toString().trim();
                if (director.isEmpty()) director = "Nieznany reżyser";

                int year = Integer.parseInt(editYear.getText().toString().trim());
                double rating = Double.parseDouble(editRating.getText().toString().trim());
                boolean watched = checkWatched.isChecked();

                long newId = MovieRepository.getInstance().generateNextId();
                Movie newMovie = new Movie(newId, title, director, year, rating, watched);

                Intent resultIntent = new Intent();
                resultIntent.putExtra(EXTRA_NEW_MOVIE, newMovie);
                setResult(RESULT_OK, resultIntent);
                finish();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Podaj poprawny rok i ocenę!", Toast.LENGTH_SHORT).show();
            } catch (IllegalArgumentException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
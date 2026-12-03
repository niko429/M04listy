package com.napertyhryhorenko.m04listazadania.ui;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.napertyhryhorenko.m04listazadania.R;
import com.napertyhryhorenko.m04listazadania.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    public interface OnMovieClickListener {
        void onMovieClick(Movie movie);
        void onMovieLongClick(Movie movie);
    }

    private final List<Movie> movies = new ArrayList<>();
    private final OnMovieClickListener listener;
    private int createCount = 0;
    private int bindCount = 0;

    public MovieAdapter(OnMovieClickListener listener) {
        this.listener = listener;
    }

    public void setMovies(List<Movie> newMovies) {
        movies.clear();
        if (newMovies != null) {
            movies.addAll(newMovies);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        createCount++;
        Log.d("RV_STATS", "onCreateViewHolder wywołane: " + createCount);
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        bindCount++;
        Log.d("RV_STATS", "onBindViewHolder wywołane: " + bindCount + " (pozycja: " + position + ")");
        Movie movie = movies.get(position);
        holder.bind(movie, listener);
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        private final TextView textTitle;
        private final TextView textDirector;
        private final TextView textRating;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.text_movie_title);
            textDirector = itemView.findViewById(R.id.text_movie_director);
            textRating = itemView.findViewById(R.id.text_movie_rating);
        }

        public void bind(Movie movie, OnMovieClickListener listener) {
            textTitle.setText(movie.getTitle());
            textDirector.setText(movie.getDirector() + " (" + movie.getReleaseYear() + ")");
            textRating.setText("Ocena: " + movie.getRating() + "/10");
            if (!movie.isWatched()) {
                itemView.setBackgroundColor(android.graphics.Color.parseColor("#FFCDD2")); // jasnoczerwony
            }
            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onMovieClick(movie);
            });
            itemView.setOnLongClickListener(v -> {
                if (listener != null) {
                    listener.onMovieLongClick(movie);
                    return true;
                }
                return false;
            });
        }
    }
}
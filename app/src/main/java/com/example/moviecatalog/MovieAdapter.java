package com.example.moviecatalog;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private ArrayList<Movie> movies;
    private OnMovieActionListener listener;

    public interface OnMovieActionListener {
        void onMovieClick(Movie movie);
        void onMovieLongClick(Movie movie, int position);
    }

    public MovieAdapter(ArrayList<Movie> movies, OnMovieActionListener listener) {
        this.movies = movies;
        this.listener = listener;
    }

    public void updateList(ArrayList<Movie> newList) {
        movies = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);

        holder.imgMovie.setImageResource(movie.getImage());
        holder.txtTitle.setText(movie.getTitle());
        holder.txtGenre.setText(movie.getGenre());
        holder.txtRating.setText("⭐ " + movie.getRating());
        holder.txtYear.setText(movie.getYear());

        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(v.getContext(), "Opening " + movie.getTitle(), Toast.LENGTH_SHORT).show();
            listener.onMovieClick(movie);
        });

        holder.itemView.setOnLongClickListener(v -> {
            listener.onMovieLongClick(movie, holder.getAdapterPosition());
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {

        ImageView imgMovie;
        TextView txtTitle, txtGenre, txtRating, txtYear;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);

            imgMovie = itemView.findViewById(R.id.imgMovie);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtGenre = itemView.findViewById(R.id.txtGenre);
            txtRating = itemView.findViewById(R.id.txtRating);
            txtYear = itemView.findViewById(R.id.txtYear);
        }
    }
}
package com.example.moviecatalog;

import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerMovies;
    Button btnToggle, btnAdd;
    EditText edtSearch;

    ArrayList<Movie> movies;
    MovieAdapter adapter;

    boolean isGrid = true;
    SharedPreferences preferences;

    ActivityResultLauncher<Intent> movieLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerMovies = findViewById(R.id.recyclerMovies);
        btnToggle = findViewById(R.id.btnToggle);
        btnAdd = findViewById(R.id.btnAdd);
        edtSearch = findViewById(R.id.edtSearch);

        preferences = getSharedPreferences("MoviePrefs", MODE_PRIVATE);
        isGrid = preferences.getBoolean("isGrid", true);

        movies = new ArrayList<>();
        addMovies();

        adapter = new MovieAdapter(movies, new MovieAdapter.OnMovieActionListener() {
            @Override
            public void onMovieClick(Movie movie) {
                Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
                intent.putExtra("title", movie.getTitle());
                intent.putExtra("genre", movie.getGenre());
                intent.putExtra("rating", movie.getRating());
                intent.putExtra("year", movie.getYear());
                intent.putExtra("description", movie.getDescription());
                intent.putExtra("image", movie.getImage());
                startActivity(intent);
            }

            @Override
            public void onMovieLongClick(Movie movie, int position) {
                Intent intent = new Intent(MainActivity.this, AddEditMovieActivity.class);
                intent.putExtra("isEdit", true);
                intent.putExtra("position", position);
                intent.putExtra("title", movie.getTitle());
                intent.putExtra("genre", movie.getGenre());
                intent.putExtra("rating", movie.getRating());
                intent.putExtra("year", movie.getYear());
                intent.putExtra("description", movie.getDescription());
                movieLauncher.launch(intent);
            }
        });
        recyclerMovies.setAdapter(adapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(
                new ItemTouchHelper.SimpleCallback(0,
                        ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {

                    @Override
                    public boolean onMove(RecyclerView recyclerView,
                                          RecyclerView.ViewHolder viewHolder,
                                          RecyclerView.ViewHolder target) {
                        return false;
                    }

                    @Override
                    public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {

                        int position = viewHolder.getAdapterPosition();

                        movies.remove(position);

                        adapter.notifyItemRemoved(position);

                        Toast.makeText(MainActivity.this,
                                "Movie Deleted",
                                Toast.LENGTH_SHORT).show();

                    }
                });

        itemTouchHelper.attachToRecyclerView(recyclerMovies);
        setLayoutMode();

        movieLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {

                        Intent data = result.getData();

                        String title = data.getStringExtra("title");
                        String genre = data.getStringExtra("genre");
                        String rating = data.getStringExtra("rating");
                        String year = data.getStringExtra("year");
                        String description = data.getStringExtra("description");
                        boolean isEdit = data.getBooleanExtra("isEdit", false);
                        int position = data.getIntExtra("position", -1);

                        if (isEdit && position != -1) {
                            movies.get(position).setTitle(title);
                            movies.get(position).setGenre(genre);
                            movies.get(position).setRating(rating);
                            movies.get(position).setYear(year);
                            movies.get(position).setDescription(description);

                            adapter.notifyItemChanged(position);
                            Toast.makeText(this, "Movie updated successfully", Toast.LENGTH_SHORT).show();
                        } else {
                            movies.add(new Movie(
                                    title,
                                    genre,
                                    rating,
                                    year,
                                    description,
                                    R.drawable.avatar
                            ));

                            adapter.notifyItemInserted(movies.size() - 1);
                            Toast.makeText(this, "Movie added successfully", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditMovieActivity.class);
            movieLauncher.launch(intent);
        });

        btnToggle.setOnClickListener(v -> {
            isGrid = !isGrid;
            preferences.edit().putBoolean("isGrid", isGrid).apply();
            setLayoutMode();
        });

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMovies(s.toString());
            }

            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void addMovies() {
        movies.add(new Movie(
                "Avatar",
                "Action • Adventure • Sci-Fi",
                "8.5",
                "2022",
                "Jake Sully lives with his family on Pandora and faces new dangers while protecting his home.",
                R.drawable.avatar
        ));

        movies.add(new Movie(
                "Inception",
                "Action • Sci-Fi • Thriller",
                "8.8",
                "2010",
                "A skilled thief enters dreams to steal secrets and complete an impossible mission.",
                R.drawable.inception
        ));

        movies.add(new Movie(
                "Interstellar",
                "Adventure • Drama • Sci-Fi",
                "8.7",
                "2014",
                "A team of astronauts travel through a wormhole in search of humanity's new home.",
                R.drawable.interstellar
        ));

        movies.add(new Movie(
                "Joker",
                "Crime • Drama • Thriller",
                "8.4",
                "2019",
                "Arthur Fleck transforms into the infamous Joker in Gotham City.",
                R.drawable.joker
        ));

        movies.add(new Movie(
                "Titanic",
                "Drama • Romance",
                "7.9",
                "1997",
                "A love story aboard the legendary Titanic before its tragic sinking.",
                R.drawable.titanic
        ));
    }

    private void setLayoutMode() {
        if (isGrid) {
            recyclerMovies.setLayoutManager(new GridLayoutManager(this, 2));
            btnToggle.setText("List");
        } else {
            recyclerMovies.setLayoutManager(new LinearLayoutManager(this));
            btnToggle.setText("Grid");
        }
    }

    private void filterMovies(String text) {
        ArrayList<Movie> filtered = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase().contains(text.toLowerCase())
                    || movie.getGenre().toLowerCase().contains(text.toLowerCase())
                    || movie.getYear().contains(text)) {
                filtered.add(movie);
            }
        }

        adapter.updateList(filtered);
    }
}
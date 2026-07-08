package com.example.moviecatalog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditMovieActivity extends AppCompatActivity {

    EditText edtMovieName, edtGenre, edtRating, edtYear, edtDescription;
    Button btnSave;

    boolean isEdit = false;
    int moviePosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_movie);

        edtMovieName = findViewById(R.id.edtMovieName);
        edtGenre = findViewById(R.id.edtGenre);
        edtRating = findViewById(R.id.edtRating);
        edtYear = findViewById(R.id.edtYear);
        edtDescription = findViewById(R.id.edtDescription);
        btnSave = findViewById(R.id.btnSave);

        Intent intent = getIntent();

        isEdit = intent.getBooleanExtra("isEdit", false);

        if (isEdit) {
            moviePosition = intent.getIntExtra("position", -1);

            edtMovieName.setText(intent.getStringExtra("title"));
            edtGenre.setText(intent.getStringExtra("genre"));
            edtRating.setText(intent.getStringExtra("rating"));
            edtYear.setText(intent.getStringExtra("year"));
            edtDescription.setText(intent.getStringExtra("description"));

            btnSave.setText("Update Movie");
        }

        btnSave.setOnClickListener(v -> saveMovie());
    }

    private void saveMovie() {
        String title = edtMovieName.getText().toString().trim();
        String genre = edtGenre.getText().toString().trim();
        String rating = edtRating.getText().toString().trim();
        String year = edtYear.getText().toString().trim();
        String description = edtDescription.getText().toString().trim();

        if (title.isEmpty() || genre.isEmpty() || rating.isEmpty()
                || year.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent resultIntent = new Intent();
        resultIntent.putExtra("title", title);
        resultIntent.putExtra("genre", genre);
        resultIntent.putExtra("rating", rating);
        resultIntent.putExtra("year", year);
        resultIntent.putExtra("description", description);
        resultIntent.putExtra("position", moviePosition);
        resultIntent.putExtra("isEdit", isEdit);

        setResult(RESULT_OK, resultIntent);
        finish();
    }
}
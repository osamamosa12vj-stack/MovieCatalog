package com.example.moviecatalog;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    ImageView imgDetails;
    TextView txtTitle, txtInfo, txtDesc;
    Button btnTrailer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        imgDetails = findViewById(R.id.imgDetails);
        txtTitle = findViewById(R.id.txtDetailsTitle);
        txtInfo = findViewById(R.id.txtDetailsInfo);
        txtDesc = findViewById(R.id.txtDetailsDesc);
        btnTrailer = findViewById(R.id.btnTrailer);

        Intent intent = getIntent();

        String title = intent.getStringExtra("title");
        String genre = intent.getStringExtra("genre");
        String rating = intent.getStringExtra("rating");
        String year = intent.getStringExtra("year");
        String description = intent.getStringExtra("description");
        int image = intent.getIntExtra("image", 0);

        imgDetails.setImageResource(image);
        txtTitle.setText(title);
        txtInfo.setText(genre + "   ⭐ " + rating + "   •   " + year);
        txtDesc.setText(description);

        btnTrailer.setOnClickListener(v -> {
            String url = "https://www.youtube.com/results?search_query="
                    + title.replace(" ", "+") + "+Official+Trailer";

            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        });
    }
}
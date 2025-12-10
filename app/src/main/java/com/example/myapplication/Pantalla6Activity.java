package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Pantalla6Activity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_6);

        Movie movie = (Movie) getIntent().getSerializableExtra("movie");

        if (movie != null) {
            setTitle(movie.getTitle());

            ImageView posterImageView = findViewById(R.id.imageView_movie_poster_detail);
            TextView titleTextView = findViewById(R.id.textView_movie_title_detail);
            TextView descriptionTextView = findViewById(R.id.textView_movie_description_detail);

            posterImageView.setImageResource(movie.getPosterResId());
            titleTextView.setText(movie.getTitle());
            descriptionTextView.setText(movie.getDescription());
        }
    }
}

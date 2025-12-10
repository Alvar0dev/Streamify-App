package com.example.myapplication;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class Pantalla5Activity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_5);

        String platformName = getIntent().getStringExtra("platform");
        setTitle(platformName);

        RecyclerView recyclerView = findViewById(R.id.recyclerView_movies);
        MovieAdapter adapter = new MovieAdapter();
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));

        // Llamada directa y síncrona al DataProvider
        List<Movie> movies = DataProvider.getMoviesForPlatform(platformName);
        adapter.submitList(movies);
    }
}

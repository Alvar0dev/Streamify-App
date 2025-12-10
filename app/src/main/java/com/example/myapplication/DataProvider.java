package com.example.myapplication;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataProvider {

    public static List<Platform> getPlatforms() {
        List<Platform> platformList = new ArrayList<>();
        platformList.add(new Platform("netflix", "Netflix", R.drawable.netflix_logo));
        platformList.add(new Platform("hbo", "HBO Max", R.drawable.hbo_max_logo));
        platformList.add(new Platform("disney", "Disney+", R.drawable.disney_plus_logo));
        platformList.add(new Platform("amazon", "Amazon Prime Video", R.drawable.amazon));
        return platformList;
    }

    public static List<Movie> getMoviesForPlatform(String platformName) {
        Map<String, List<Movie>> moviesByPlatform = new HashMap<>();

        // Películas para Netflix
        List<Movie> netflixMovies = new ArrayList<>();
        netflixMovies.add(new Movie("Pulp Fiction", "Una película de gangsters.", R.drawable.pulp_fiction));
        netflixMovies.add(new Movie("El Irlandés", "Un sicario recuerda su vida y los crímenes que cometió.", R.drawable.irlandes)); // Placeholder

        // Películas para HBO Max
        List<Movie> hboMovies = new ArrayList<>();
        hboMovies.add(new Movie("The Dark Knight", "Batman se enfrenta al Joker.", R.drawable.the_dark_knight));
        hboMovies.add(new Movie("El Señor de los Anillos", "Un hobbit debe destruir un anillo poderoso.", R.drawable.the_godfather)); // Placeholder

        // Películas para Disney+
        List<Movie> disneyMovies = new ArrayList<>();
        disneyMovies.add(new Movie("Avengers: Endgame", "Los Vengadores se reúnen para deshacer las acciones de Thanos.", R.drawable.pulp_fiction)); // Placeholder
        disneyMovies.add(new Movie("Buscando a Nemo", "Un pez payaso emprende un viaje para encontrar a su hijo perdido.", R.drawable.buscando_nemo));
        disneyMovies.add(new Movie("Forrest Gump", "La vida de un hombre sencillo con un gran corazón.", R.drawable.forest_gump));
        disneyMovies.add(new Movie("El Rey León", "Un joven príncipe león huye de su reino solo para aprender el verdadero significado de la responsabilidad y la valentía.", R.drawable.rey_leon));

        // Películas para Amazon Prime Video
        List<Movie> amazonMovies = new ArrayList<>();
        amazonMovies.add(new Movie("The Godfather", "El patriarca de una familia de la mafia transfiere el control de su imperio clandestino a su reacio hijo.", R.drawable.the_godfather));

        moviesByPlatform.put("Netflix", netflixMovies);
        moviesByPlatform.put("HBO Max", hboMovies);
        moviesByPlatform.put("Disney+", disneyMovies);
        moviesByPlatform.put("Amazon Prime Video", amazonMovies);

        // Devolver la lista de la plataforma solicitada, o una lista vacía si no existe
        return moviesByPlatform.getOrDefault(platformName, new ArrayList<>());
    }
}

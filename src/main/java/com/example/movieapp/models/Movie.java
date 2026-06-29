package com.example.movieapp.models;

public class Movie {
    private String title;
    private String genre;
    private String duration;
    private String posterPath;

    public Movie() {}

    public Movie(String title, String genre, String duration, String posterPath) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.posterPath = posterPath;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getDuration() {
        return duration;
    }

    public String getPoster() {
        return posterPath;
    }
}

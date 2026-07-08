package com.example.moviecatalog;

public class Movie {

    private String title;
    private String genre;
    private String rating;
    private String year;
    private String description;
    private int image;

    public Movie(String title,
                 String genre,
                 String rating,
                 String year,
                 String description,
                 int image) {

        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.year = year;
        this.description = description;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }
}
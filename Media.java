package model;

import java.io.Serializable;

public abstract class Media implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String title;
    private String genre;
    private double rating;
    private String status;
    private String review;

    public Media(String id, String title, String genre, double rating,
                 String status, String review) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.status = status;
        this.review = review;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public double getRating() { return rating; }
    public String getStatus() { return status; }
    public String getReview() { return review; }

    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setRating(double rating) { this.rating = rating; }
    public void setStatus(String status) { this.status = status; }
    public void setReview(String review) { this.review = review; }

    public abstract String getType();
    public abstract String getProgress();
}

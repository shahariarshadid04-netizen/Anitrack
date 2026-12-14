package model;

public class Movie extends Media {
    private static final long serialVersionUID = 1L;

    private int durationMinutes;

    public Movie(String id, String title, String genre, double rating,
                 String status, String review, int durationMinutes) {
        super(id, title, genre, rating, status, review);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getType() { return "Movie"; }

    @Override
    public String getProgress() {
        return durationMinutes + " min";
    }
}

package model;

public class Anime extends Media {
    private static final long serialVersionUID = 1L;

    private int episodesWatched;
    private int totalEpisodes;

    public Anime(String id, String title, String genre, double rating,
                 String status, String review, int episodesWatched,
                 int totalEpisodes) {
        super(id, title, genre, rating, status, review);
        this.episodesWatched = episodesWatched;
        this.totalEpisodes = totalEpisodes;
    }

    public int getEpisodesWatched() { return episodesWatched; }
    public int getTotalEpisodes() { return totalEpisodes; }

    public void setEpisodesWatched(int episodesWatched) {
        this.episodesWatched = episodesWatched;
    }

    public void setTotalEpisodes(int totalEpisodes) {
        this.totalEpisodes = totalEpisodes;
    }

    @Override
    public String getType() { return "Anime"; }

    @Override
    public String getProgress() {
        return episodesWatched + " / " + (totalEpisodes == 0 ? "?" : totalEpisodes);
    }
}

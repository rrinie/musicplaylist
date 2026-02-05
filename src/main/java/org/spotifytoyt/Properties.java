package org.spotifytoyt;

public class Properties {
    private String title;
    private String artist;
    private String album;
    private String spotifyId; // Changed to String
    private String youtubeId;

    public Properties(String title, String artist, String album, String spotifyId){
        this.album = album;
        this.title = title;
        this.artist = artist;
        this.spotifyId = spotifyId;
    }

    // Logic Fix: This now combines the actual data values
    public String getSearchQuery() {
        // We use the 'this' keyword to refer to the object's own data
        return this.artist + " " + this.title + " official audio";
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getYoutubeId() { return youtubeId; }
    public void setYoutubeId(String youtubeId) { this.youtubeId = youtubeId; }
}
package com.example.menu;

public class Song {
    private String title;
    private String artist;
    private int imageResId;
    private int songResId; // Resource ID untuk file musik di res/raw

    public Song(String title, String artist, int imageResId, int songResId) {
        this.title = title;
        this.artist = artist;
        this.imageResId = imageResId;
        this.songResId = songResId;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getImageResId() {
        return imageResId;
    }

    public int getSongResId() {
        return songResId;
    }
}
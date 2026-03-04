package com.example.menu;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String name;
    private String details;
    private int imageResId;
    private List<Song> songs;

    public Playlist(String name, String details, int imageResId) {
        this.name = name;
        this.details = details;
        this.imageResId = imageResId;
        this.songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getDetails() {
        return details;
    }

    public int getImageResId() {
        return imageResId;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
        updateDetails();
    }

    public void addSong(Song song) {
        if (!songs.contains(song)) {
            songs.add(song);
            updateDetails();
        }
    }

    private void updateDetails() {
        this.details = "Playlist • " + songs.size() + " songs";
    }
}
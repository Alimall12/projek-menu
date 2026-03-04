package com.example.menu;

import java.util.ArrayList;
import java.util.List;

public class SongManager {
    private static SongManager instance;
    private List<Song> allSongs;
    private List<Song> currentQueue;
    private int currentIndex = 0;

    private SongManager() {
        allSongs = new ArrayList<>();
        // Inisialisasi data dummy
        allSongs.add(new Song("One Of The Girls", "The Weeknd", R.drawable.ic_launcher_background, 0));
        allSongs.add(new Song("Folded", "Kehlani", R.drawable.ic_launcher_background, 0));
        allSongs.add(new Song("2112", "Reality Club", R.drawable.ic_launcher_background, 0));
        allSongs.add(new Song("Neu Roses", "Daniel Caesar", R.drawable.ic_launcher_background, 0));
        
        currentQueue = new ArrayList<>(allSongs);
    }

    public static synchronized SongManager getInstance() {
        if (instance == null) {
            instance = new SongManager();
        }
        return instance;
    }

    public List<Song> getSongList() {
        return currentQueue;
    }
    
    public List<Song> getAllSongs() {
        return allSongs;
    }

    public void setSongList(List<Song> songs) {
        this.currentQueue = new ArrayList<>(songs);
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public void setCurrentIndex(int index) {
        this.currentIndex = index;
    }

    public Song getCurrentSong() {
        if (currentQueue.isEmpty()) return null;
        return currentQueue.get(currentIndex);
    }

    public Song getNextSong() {
        if (currentQueue.isEmpty()) return null;
        currentIndex = (currentIndex + 1) % currentQueue.size();
        return getCurrentSong();
    }

    public Song getPreviousSong() {
        if (currentQueue.isEmpty()) return null;
        currentIndex = (currentIndex - 1 + currentQueue.size()) % currentQueue.size();
        return getCurrentSong();
    }
}
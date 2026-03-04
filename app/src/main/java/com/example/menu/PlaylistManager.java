package com.example.menu;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class PlaylistManager {
    private static PlaylistManager instance;
    private List<Playlist> playlistList;
    private static final String PREF_NAME = "MusicAppPrefs";
    private static final String KEY_PLAYLISTS = "Playlists";

    private PlaylistManager() {
        playlistList = new ArrayList<>();
    }

    public static synchronized PlaylistManager getInstance() {
        if (instance == null) {
            instance = new PlaylistManager();
        }
        return instance;
    }

    public void loadPlaylists(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = sharedPreferences.getString(KEY_PLAYLISTS, null);
        
        if (json != null) {
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<Playlist>>() {}.getType();
            playlistList = gson.fromJson(json, type);
        } else {
            // Data Default jika kosong
            playlistList.add(new Playlist("My Favorites", "Playlist • 0 songs", R.drawable.ic_launcher_background));
            savePlaylists(context);
        }
    }

    public void savePlaylists(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(playlistList);
        editor.putString(KEY_PLAYLISTS, json);
        editor.apply();
    }

    public List<Playlist> getPlaylistList() {
        return playlistList;
    }

    public void addPlaylist(Context context, Playlist playlist) {
        playlistList.add(0, playlist);
        savePlaylists(context);
    }
}
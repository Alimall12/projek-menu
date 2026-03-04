package com.example.menu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SecondFragment extends Fragment {

    public SecondFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_second_fragment, container, false);

        RecyclerView rvPlaylists = view.findViewById(R.id.rv_playlists);
        rvPlaylists.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Playlist> playlists = new ArrayList<>();
        // Anda dapat mengganti R.drawable.ic_launcher_background dengan gambar Anda sendiri di folder res/drawable
        playlists.add(new Playlist("My Favorites", "Playlist • 50 songs", R.drawable.ic_launcher_background));
        playlists.add(new Playlist("Workout Mix", "Playlist • 25 songs", R.drawable.ic_launcher_background));
        playlists.add(new Playlist("Chill Vibes", "Playlist • 40 songs", R.drawable.ic_launcher_background));
        playlists.add(new Playlist("Rock Classics", "Playlist • 30 songs", R.drawable.ic_launcher_background));
        playlists.add(new Playlist("Focus Flow", "Playlist • 15 songs", R.drawable.ic_launcher_background));
        playlists.add(new Playlist("Top Hits 2023", "Playlist • 100 songs", R.drawable.ic_launcher_background));

        PlaylistAdapter adapter = new PlaylistAdapter(playlists);
        rvPlaylists.setAdapter(adapter);

        return view;
    }
}
package com.example.menu;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public class MainFragment extends Fragment {

    public MainFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        RecyclerView rvRecentlyPlayed = view.findViewById(R.id.rv_recently_played);
        rvRecentlyPlayed.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Song> songs = new ArrayList<>();
        songs.add(new Song("Blinding Lights", "The Weeknd"));
        songs.add(new Song("Stay", "The Kid LAROI & Justin Bieber"));
        songs.add(new Song("Levitating", "Dua Lipa"));
        songs.add(new Song("Peaches", "Justin Bieber"));
        songs.add(new Song("Montero", "Lil Nas X"));
        songs.add(new Song("Heat Waves", "Glass Animals"));

        SongAdapter adapter = new SongAdapter(songs, song -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).playSong(song);
            }
        });
        rvRecentlyPlayed.setAdapter(adapter);

        return view;
    }
}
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
import java.util.List;

public class MainFragment extends Fragment {

    public MainFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        RecyclerView rvRecentlyPlayed = view.findViewById(R.id.rv_recently_played);
        rvRecentlyPlayed.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Song> songs = SongManager.getInstance().getSongList();
        
        SongAdapter adapter = new SongAdapter(songs);
        rvRecentlyPlayed.setAdapter(adapter);

        return view;
    }
}
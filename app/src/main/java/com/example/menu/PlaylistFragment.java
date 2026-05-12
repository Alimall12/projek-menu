package com.example.menu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class PlaylistFragment extends Fragment {

    public PlaylistFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_playlist, container, false);
        
        LinearLayout emptyState = view.findViewById(R.id.empty_state);
        Button btnAddPlaylist = view.findViewById(R.id.btn_add_playlist);
        
        // For now, we'll just show the empty state.
        // In a real app, you'd check if a database/list is empty.
        emptyState.setVisibility(View.VISIBLE);
        
        btnAddPlaylist.setOnClickListener(v -> {
            // Logic to add new playlist
        });

        return view;
    }
}
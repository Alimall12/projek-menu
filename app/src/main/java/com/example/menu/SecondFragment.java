package com.example.menu;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class SecondFragment extends Fragment {

    private PlaylistAdapter adapter;

    public SecondFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_second_fragment, container, false);

        RecyclerView rvPlaylists = view.findViewById(R.id.rv_playlists);
        rvPlaylists.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PlaylistAdapter(PlaylistManager.getInstance().getPlaylistList());
        rvPlaylists.setAdapter(adapter);

        ExtendedFloatingActionButton fabAdd = view.findViewById(R.id.fab_add_playlist);
        fabAdd.setOnClickListener(v -> showAddPlaylistDialog());

        return view;
    }

    private void showAddPlaylistDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("New Playlist");

        final EditText input = new EditText(getContext());
        input.setHint("Enter playlist name");
        input.setPadding(50, 40, 50, 40);
        builder.setView(input);

        builder.setPositiveButton("Create", (dialog, which) -> {
            String name = input.getText().toString();
            if (!name.isEmpty()) {
                Playlist newPlaylist = new Playlist(name, "Playlist • 0 songs", R.drawable.ic_launcher_background);
                PlaylistManager.getInstance().addPlaylist(newPlaylist);
                adapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "Playlist Created", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Name cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, id) -> dialog.cancel());
        builder.show();
    }
}
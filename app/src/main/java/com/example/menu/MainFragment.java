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

public class MainFragment extends Fragment {

    public MainFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        RecyclerView rvRecentlyPlayed = view.findViewById(R.id.rv_recently_played);
        rvRecentlyPlayed.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Song> songs = new ArrayList<>();

        // --- CONTOH MENAMBAHKAN LAGU BARU DAN COVER ALBUM ---
        // Parameter: (Judul, Artis, ID Gambar Cover, ID File Musik)
        
        // 1. Lagu dengan gambar custom (Pastikan gambar 'album_cover_1' ada di res/drawable)
        // songs.add(new Song("Nama Lagu Baru", "Nama Artis", R.drawable.album_cover_1, R.raw.nama_lagu_1));

        // 2. Dummy data menggunakan resource default bawaan Android
        songs.add(new Song("Neu Roses", "Daniel Caesar", R.drawable.daniel_caesar, R.raw.neu_roses));
        songs.add(new Song("2112", "Reality Club", R.drawable.reality_club, R.raw.rc2112));
        songs.add(new Song("Folded", "Kehlani", R.drawable.kehlani, R.raw.folded));
        songs.add(new Song("One of The Girls", "The Weeknd, JENNIE, Lily Rose", R.drawable.theweeknd, R.raw.one_of_the_girls));


        SongAdapter adapter = new SongAdapter(songs);
        rvRecentlyPlayed.setAdapter(adapter);

        return view;
    }
}
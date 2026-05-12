package com.example.menu;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        String title = getIntent().getStringExtra("title");
        String artist = getIntent().getStringExtra("artist");

        TextView tvTitle = findViewById(R.id.player_song_title);
        TextView tvArtist = findViewById(R.id.player_artist_name);
        ImageView btnBack = findViewById(R.id.btn_back);

        tvTitle.setText(title);
        tvArtist.setText(artist);

        btnBack.setOnClickListener(v -> finish());
    }
}
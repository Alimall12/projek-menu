package com.example.menu;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailSongActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private ImageView btnPlay;
    private SeekBar seekBar;
    private Handler handler = new Handler();
    private boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_song);

        ImageView ivCover = findViewById(R.id.detail_song_image);
        ImageView ivBgBlur = findViewById(R.id.detail_bg_blur);
        TextView tvTitle = findViewById(R.id.detail_song_title);
        TextView tvArtist = findViewById(R.id.detail_song_artist);
        ImageView btnBack = findViewById(R.id.btn_back);
        btnPlay = findViewById(R.id.btn_play);
        seekBar = findViewById(R.id.seekBar);

        String title = getIntent().getStringExtra("song_title");
        String artist = getIntent().getStringExtra("song_artist");
        int imageResId = getIntent().getIntExtra("song_image", R.drawable.ic_launcher_background);
        int songResId = getIntent().getIntExtra("song_id", 0);

        tvTitle.setText(title);
        tvArtist.setText(artist);
        ivCover.setImageResource(imageResId);
        ivBgBlur.setImageResource(imageResId);

        if (songResId != 0) {
            mediaPlayer = MediaPlayer.create(this, songResId);
            setupSeekBar();
        } else {
            Toast.makeText(this, "File lagu tidak ditemukan", Toast.LENGTH_SHORT).show();
        }

        btnPlay.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                if (isPlaying) {
                    mediaPlayer.pause();
                    btnPlay.setImageResource(R.drawable.ic_play);
                } else {
                    mediaPlayer.start();
                    btnPlay.setImageResource(R.drawable.ic_pause);
                    updateSeekBar();
                }
                isPlaying = !isPlaying;
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void setupSeekBar() {
        seekBar.setMax(mediaPlayer.getDuration());
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void updateSeekBar() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            seekBar.setProgress(mediaPlayer.getCurrentPosition());
            handler.postDelayed(this::updateSeekBar, 1000);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        handler.removeCallbacksAndMessages(null);
    }
}
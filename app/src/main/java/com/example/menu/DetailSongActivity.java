package com.example.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailSongActivity extends AppCompatActivity {

    private MusicService musicService;
    private boolean isBound = false;
    private ImageView btnPlay, btnNext, btnPrevious;
    private ImageView ivCover, ivBgBlur;
    private TextView tvTitle, tvArtist;
    private SeekBar seekBar;
    private Handler handler = new Handler();

    private ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            MusicService.MusicBinder binder = (MusicService.MusicBinder) service;
            musicService = binder.getService();
            isBound = true;
            
            Song current = SongManager.getInstance().getCurrentSong();
            if (current != null) {
                updateUI(current);
                musicService.playSong(current.getSongResId());
                btnPlay.setImageResource(R.drawable.ic_pause);
                setupSeekBar();
                updateSeekBar();
            }
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isBound = false;
        }
    };

    public static void start(Context context) {
        Intent intent = new Intent(context, DetailSongActivity.class);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_song);

        ivCover = findViewById(R.id.detail_song_image);
        ivBgBlur = findViewById(R.id.detail_bg_blur);
        tvTitle = findViewById(R.id.detail_song_title);
        tvArtist = findViewById(R.id.detail_song_artist);
        ImageView btnBack = findViewById(R.id.btn_back);
        btnPlay = findViewById(R.id.btn_play);
        btnNext = findViewById(R.id.btn_next);
        btnPrevious = findViewById(R.id.btn_previous);
        seekBar = findViewById(R.id.seekBar);

        Song current = SongManager.getInstance().getCurrentSong();
        if (current != null) updateUI(current);

        Intent intent = new Intent(this, MusicService.class);
        bindService(intent, connection, Context.BIND_AUTO_CREATE);
        startService(intent);

        btnPlay.setOnClickListener(v -> {
            if (isBound && musicService != null) {
                if (musicService.isPlaying()) {
                    musicService.pauseSong();
                    btnPlay.setImageResource(R.drawable.ic_play);
                } else {
                    musicService.resumeSong();
                    btnPlay.setImageResource(R.drawable.ic_pause);
                    updateSeekBar();
                }
            }
        });

        btnNext.setOnClickListener(v -> {
            if (isBound && musicService != null) {
                Song nextSong = SongManager.getInstance().getNextSong();
                if (nextSong != null) {
                    updateUI(nextSong);
                    musicService.playSong(nextSong.getSongResId());
                    btnPlay.setImageResource(R.drawable.ic_pause);
                    setupSeekBar();
                }
            }
        });

        btnPrevious.setOnClickListener(v -> {
            if (isBound && musicService != null) {
                Song prevSong = SongManager.getInstance().getPreviousSong();
                if (prevSong != null) {
                    updateUI(prevSong);
                    musicService.playSong(prevSong.getSongResId());
                    btnPlay.setImageResource(R.drawable.ic_pause);
                    setupSeekBar();
                }
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void updateUI(Song song) {
        tvTitle.setText(song.getTitle());
        tvArtist.setText(song.getArtist());
        ivCover.setImageResource(song.getImageResId());
        ivBgBlur.setImageResource(song.getImageResId());
    }

    private void setupSeekBar() {
        if (musicService != null) {
            seekBar.setMax(musicService.getDuration());
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    if (fromUser && musicService != null) {
                        musicService.seekTo(progress);
                    }
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {}

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {}
            });
        }
    }

    private void updateSeekBar() {
        if (isBound && musicService != null && musicService.isPlaying()) {
            seekBar.setProgress(musicService.getCurrentPosition());
            handler.postDelayed(this::updateSeekBar, 1000);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isBound) {
            unbindService(connection);
            isBound = false;
        }
        handler.removeCallbacksAndMessages(null);
    }
}
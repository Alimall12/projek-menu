package com.example.menu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {

    private LinearLayout miniPlayer;
    private TextView miniSongTitle, miniArtistName;
    private ImageView btnMiniPlay;
    private String currentTitle, currentArtist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Spotify Clone");
        }

        TabLayout tabLayout = findViewById(R.id.tab_layout);
        tabLayout.addTab(tabLayout.newTab().setText("Home"));
        tabLayout.addTab(tabLayout.newTab().setText("Playlist"));
        tabLayout.addTab(tabLayout.newTab().setText("Profile"));

        final ViewPager viewPager = findViewById(R.id.pager);
        PagerAdapter pagerAdapter = new PagerAdapter(getSupportFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(pagerAdapter);
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }
            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}
            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Mini Player Initialization
        miniPlayer = findViewById(R.id.mini_player);
        miniSongTitle = findViewById(R.id.mini_song_title);
        miniArtistName = findViewById(R.id.mini_artist_name);
        btnMiniPlay = findViewById(R.id.btn_mini_play);

        miniPlayer.setOnClickListener(v -> {
            if (currentTitle != null) {
                Intent intent = new Intent(MainActivity.this, PlayerActivity.class);
                intent.putExtra("title", currentTitle);
                intent.putExtra("artist", currentArtist);
                startActivity(intent);
            }
        });
    }

    public void playSong(Song song) {
        currentTitle = song.getTitle();
        currentArtist = song.getArtist();
        
        miniSongTitle.setText(currentTitle);
        miniArtistName.setText(currentArtist);
        miniPlayer.setVisibility(View.VISIBLE);
        btnMiniPlay.setImageResource(android.R.drawable.ic_media_pause);
    }
}
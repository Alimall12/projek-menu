package com.example.menu;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

public class PagerAdapter extends FragmentStatePagerAdapter {
    private int numTab;

    public PagerAdapter(@NonNull FragmentManager fm, int numTab) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        this.numTab = numTab;
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new MainFragment();
            case 1:
                return new PlaylistFragment();
            case 2:
                return new ProfileFragment();
            default:
                return new MainFragment();
        }
    }

    @Override
    public int getCount() {
        return numTab;
    }
}
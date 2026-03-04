package com.example.menu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SecondFragment extends Fragment {

    // Constructor kosong wajib ada untuk Fragment
    public SecondFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Baris ini menghubungkan Fragment dengan layout XML-nya
        // Pastikan Anda memiliki file layout bernama fragment_second.xml (atau sesuaikan namanya)
        return inflater.inflate(R.layout.activity_second_fragment, container, false);
    }
}
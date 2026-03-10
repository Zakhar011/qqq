package com.example.a52;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;


public class PinkFragment extends Fragment {


    public PinkFragment() {
        // Required empty public constructor
    }


    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        Button backButton = view.findViewById(R.id.button_back);

        backButton.setOnClickListener(v -> {

            // Возврат к предыдущему фрагменту
            requireActivity()
                    .getSupportFragmentManager()
                    .popBackStack();

        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_pink, container, false);
    }
}
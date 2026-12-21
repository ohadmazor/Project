package com.example.project;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

public class MatchesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_matches, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageButton btnPrevMonth = view.findViewById(R.id.btnPrevMonth);
        ImageButton btnNextMonth = view.findViewById(R.id.btnNextMonth);
        MaterialButton btnGenerateSchedule = view.findViewById(R.id.btnGenerateSchedule);

        btnPrevMonth.setOnClickListener(v ->
                Toast.makeText(requireContext(), "מבצע: מעבר לחודש קודם", Toast.LENGTH_SHORT).show());

        btnNextMonth.setOnClickListener(v ->
                Toast.makeText(requireContext(), "מבצע: מעבר לחודש הבא", Toast.LENGTH_SHORT).show());

        btnGenerateSchedule.setOnClickListener(v ->
                Toast.makeText(requireContext(), "מבצע: יצירת לוח משחקים אוטומטי", Toast.LENGTH_SHORT).show());
    }
}
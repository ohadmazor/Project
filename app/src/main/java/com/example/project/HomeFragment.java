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
import com.google.android.material.card.MaterialCardView;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageButton btnHomeSettings = view.findViewById(R.id.btnHomeSettings);
        MaterialCardView cardTournamentSummary = view.findViewById(R.id.cardTournamentSummary);
        MaterialCardView cardVenues = view.findViewById(R.id.cardVenues);
        MaterialCardView cardMatchesCount = view.findViewById(R.id.cardMatchesCount);
        MaterialCardView cardTeamsCount = view.findViewById(R.id.cardTeamsCount);

        MaterialButton btnGoTeams = view.findViewById(R.id.btnGoTeams);
        MaterialButton btnGoMatches = view.findViewById(R.id.btnGoMatches);
        MaterialButton btnGoAi = view.findViewById(R.id.btnGoAi);

        // מעבר למסכים אחרים באמצעות כפתורים
        btnGoTeams.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.nav_teams);
            }
        });

        btnGoMatches.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.nav_matches);
            }
        });

        btnGoAi.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.nav_ai);
            }
        });

        // רכיבים שמבצעים פעולה אחרת -> Toast
        btnHomeSettings.setOnClickListener(v ->
                Toast.makeText(requireContext(), "מבצע: פתיחת הגדרות טורניר", Toast.LENGTH_SHORT).show());

        cardTournamentSummary.setOnClickListener(v ->
                Toast.makeText(requireContext(), "מבצע: הצגת פרטי הטורניר", Toast.LENGTH_SHORT).show());

        cardVenues.setOnClickListener(v ->
                Toast.makeText(requireContext(), "מבצע: הצגת סקירת מגרשים", Toast.LENGTH_SHORT).show());

        cardMatchesCount.setOnClickListener(v ->
                Toast.makeText(requireContext(), "מבצע: הצגת סקירת משחקים", Toast.LENGTH_SHORT).show());

        cardTeamsCount.setOnClickListener(v ->
                Toast.makeText(requireContext(), "מבצע: הצגת סקירת קבוצות", Toast.LENGTH_SHORT).show());
    }
}
package com.example.dawanlocations.presentation;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.dawanlocations.R;
import com.example.dawanlocations.presentation.details.DetailsFragment;
import com.example.dawanlocations.presentation.map.MapFragment;

/**
 * Activité hôte : affiche la Map et le fragment de détails.
 */
public class MainActivity extends AppCompatActivity implements MapFragment.OnCenterSelectedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Charge le layout principal.
        setContentView(R.layout.activity_main);

        // Initialise les fragments au premier lancement.
        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.mapContainer, MapFragment.newInstance())
                    .replace(R.id.detailsContainer, DetailsFragment.newInstance())
                    .commit();
        }
    }

    @Override
    public void onCenterSelected(long centerId) {
        // Quand l'utilisateur clique une épingle : on demande au fragment de détails d'afficher l'adresse.
        DetailsFragment details = (DetailsFragment) getSupportFragmentManager()
                .findFragmentById(R.id.detailsContainer);

        if (details != null) {
            details.showCenter(centerId);
        }
    }
}

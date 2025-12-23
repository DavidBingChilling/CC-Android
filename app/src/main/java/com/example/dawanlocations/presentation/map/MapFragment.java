package com.example.dawanlocations.presentation.map;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.dawanlocations.R;
import com.example.dawanlocations.domain.model.LocationCenter;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Fragment qui affiche Google Maps et les centres Dawan.
 */
public class MapFragment extends Fragment implements OnMapReadyCallback {

    /**
     * Callback vers l'activité pour notifier qu'un centre est sélectionné.
     */
    public interface OnCenterSelectedListener {
        void onCenterSelected(long centerId);
    }

    private OnCenterSelectedListener listener;

    private MapView mapView;
    private GoogleMap googleMap;
    private CircularProgressIndicator progress;

    private MapViewModel viewModel;

    // Association Marker -> ID du centre
    private final Map<Marker, Long> markerToId = new HashMap<>();

    /**
     * Factory simple
     */
    public static MapFragment newInstance() {
        return new MapFragment();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        // Récupère le listener si l'activité l'implémente
        if (context instanceof OnCenterSelectedListener) {
            listener = (OnCenterSelectedListener) context;
        }
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        return inflater.inflate(R.layout.fragment_map, container, false);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);

        // Récupération des vues
        mapView = view.findViewById(R.id.mapView);
        progress = view.findViewById(R.id.progress);

        // Initialisation de la MapView
        mapView.onCreate(savedInstanceState);
        mapView.getMapAsync(this);

        // ViewModel partagé avec l'activité
        viewModel = new ViewModelProvider(requireActivity())
                .get(MapViewModel.class);

        // Observe la liste des centres
        viewModel.getCenters().observe(
                getViewLifecycleOwner(),
                this::renderMarkers
        );

        // Observe l'état de chargement
        viewModel.getLoading().observe(
                getViewLifecycleOwner(),
                isLoading -> {
                    progress.setVisibility(
                            isLoading != null && isLoading
                                    ? View.VISIBLE
                                    : View.GONE
                    );
                }
        );

        // Observe les messages (erreurs, info)
        viewModel.getToastMessage().observe(
                getViewLifecycleOwner(),
                msg -> {
                    if (msg != null && !msg.isBlank()) {
                        Toast.makeText(
                                requireContext(),
                                msg,
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );

        // Lancement du chargement initial
        viewModel.refresh();
    }

    @Override
    public void onMapReady(@NonNull GoogleMap map) {
        googleMap = map;

        // Click sur un marker
        googleMap.setOnMarkerClickListener(marker -> {
            Long id = markerToId.get(marker);
            if (id != null) {
                viewModel.selectCenterById(id);
                if (listener != null) {
                    listener.onCenterSelected(id);
                }
            }
            // Laisse Google afficher l'info window
            return false;
        });
    }

    /**
     * Ajoute les markers et centre la caméra.
     */
    private void renderMarkers(List<LocationCenter> centers) {
        if (googleMap == null) return;

        googleMap.clear();
        markerToId.clear();

        if (centers == null || centers.isEmpty()) return;

        LatLng firstValidPosition = null;

        for (LocationCenter c : centers) {

            // Sécurité coordonnées
            if (c.getLatitude() == 0 || c.getLongitude() == 0) {
                continue;
            }

            LatLng position = new LatLng(
                    c.getLatitude(),
                    c.getLongitude()
            );

            Marker marker = googleMap.addMarker(
                    new MarkerOptions()
                            .position(position)
                            .title(c.getName())
            );

            if (marker != null) {
                markerToId.put(marker, c.getId());

                if (firstValidPosition == null) {
                    firstValidPosition = position;
                }
            }
        }

        // Déplacement caméra pour rendre les centres visibles
        if (firstValidPosition != null) {
            googleMap.moveCamera(
                    CameraUpdateFactory.newLatLngZoom(
                            firstValidPosition,
                            6f
                    )
            );
        }
    }

    // ----- Cycle de vie MapView -----

    @Override
    public void onStart() {
        super.onStart();
        mapView.onStart();
    }

    @Override
    public void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    public void onPause() {
        mapView.onPause();
        super.onPause();
    }

    @Override
    public void onStop() {
        mapView.onStop();
        super.onStop();
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        mapView.onLowMemory();
    }

    @Override
    public void onDestroyView() {
        mapView.onDestroy();
        super.onDestroyView();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        mapView.onSaveInstanceState(outState);
    }
}

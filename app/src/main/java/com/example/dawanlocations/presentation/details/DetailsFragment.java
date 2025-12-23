package com.example.dawanlocations.presentation.details;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.dawanlocations.R;
import com.example.dawanlocations.presentation.map.MapViewModel;

/**
 * Fragment qui affiche l'adresse du centre sélectionné.
 */
public class DetailsFragment extends Fragment {

    private TextView detailsText;
    private MapViewModel viewModel;

    // Factory simple.
    public static DetailsFragment newInstance() {
        return new DetailsFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate de l'UI.
        return inflater.inflate(R.layout.fragment_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Récupère les vues.
        detailsText = view.findViewById(R.id.detailsText);

        // Partage le même ViewModel que la Map (scopé à l'activité).
        viewModel = new ViewModelProvider(requireActivity()).get(MapViewModel.class);

        // Observe le centre sélectionné pour afficher l'adresse.
        viewModel.getSelectedCenter().observe(getViewLifecycleOwner(), center -> {
            if (center == null) {
                detailsText.setText(getString(R.string.no_selection));
            } else {
                detailsText.setText(center.getFullAddress());
            }
        });
    }

    // Demande au ViewModel de sélectionner un centre via son id.
    public void showCenter(long centerId) {
        viewModel.selectCenterById(centerId);
    }
}

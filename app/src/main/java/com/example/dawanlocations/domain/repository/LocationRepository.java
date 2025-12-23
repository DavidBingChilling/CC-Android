package com.example.dawanlocations.domain.repository;

import androidx.lifecycle.LiveData;

import com.example.dawanlocations.domain.model.LocationCenter;
import com.example.dawanlocations.utils.Result;

import java.util.List;

/**
 * Contrat "métier" : l'UI ne dépend pas du réseau ni de SQLite.
 */
public interface LocationRepository {

    // Flux observable des centres stockés en local (SQLite).
    LiveData<List<LocationCenter>> observeCenters();

    // Rafraîchit depuis le réseau, sauvegarde en base, puis renvoie un résultat.
    Result<Integer> refreshCenters();
}

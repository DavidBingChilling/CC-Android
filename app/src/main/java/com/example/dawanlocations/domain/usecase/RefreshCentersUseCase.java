package com.example.dawanlocations.domain.usecase;

import com.example.dawanlocations.domain.repository.LocationRepository;
import com.example.dawanlocations.utils.Result;

/**
 * Use case : action utilisateur "mettre à jour" (ou au démarrage).
 */
public class RefreshCentersUseCase {

    private final LocationRepository repository;

    // Injection du repository pour faciliter les tests.
    public RefreshCentersUseCase(LocationRepository repository) {
        this.repository = repository;
    }

    // Lance un rafraîchissement réseau -> base locale.
    public Result<Integer> execute() {
        return repository.refreshCenters();
    }
}

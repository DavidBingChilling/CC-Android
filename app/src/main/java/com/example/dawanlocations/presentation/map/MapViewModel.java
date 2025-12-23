package com.example.dawanlocations.presentation.map;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.dawanlocations.data.repository.LocationRepositoryImpl;
import com.example.dawanlocations.domain.model.LocationCenter;
import com.example.dawanlocations.domain.repository.LocationRepository;
import com.example.dawanlocations.domain.usecase.RefreshCentersUseCase;
import com.example.dawanlocations.utils.Result;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ViewModel : contient l'état de l'écran et orchestre "réseau -> SQLite".
 */
public class MapViewModel extends AndroidViewModel {

    private final LocationRepository repository;
    private final RefreshCentersUseCase refreshUseCase;

    private final LiveData<List<LocationCenter>> centers;

    private final MutableLiveData<Boolean> loading = new MutableLiveData<>(false);
    private final MutableLiveData<String> toastMessage = new MutableLiveData<>(null);

    private final MutableLiveData<LocationCenter> selectedCenter = new MutableLiveData<>(null);

    // Exécuteur simple pour ne pas bloquer le thread UI.
    private final ExecutorService io = Executors.newSingleThreadExecutor();

    public MapViewModel(@NonNull Application application) {
        super(application);

        // Construit le repository (SQLite + Retrofit).
        repository = new LocationRepositoryImpl(application);
        refreshUseCase = new RefreshCentersUseCase(repository);

        // Observe les centres stockés en local.
        centers = repository.observeCenters();
    }

    // Renvoie la liste observable des centres.
    public LiveData<List<LocationCenter>> getCenters() {
        return centers;
    }

    // Renvoie l'état de chargement (pour un loader).
    public LiveData<Boolean> getLoading() {
        return loading;
    }

    // Renvoie les messages à afficher (Toast).
    public LiveData<String> getToastMessage() {
        return toastMessage;
    }

    // Renvoie le centre actuellement sélectionné.
    public LiveData<LocationCenter> getSelectedCenter() {
        return selectedCenter;
    }

    // Sélectionne un centre à partir de son id (en cherchant dans la liste).
    public void selectCenterById(long id) {
        List<LocationCenter> current = centers.getValue();
        if (current == null) {
            selectedCenter.setValue(null);
            return;
        }

        for (LocationCenter c : current) {
            if (c.getId() == id) {
                selectedCenter.setValue(c);
                return;
            }
        }

        // Si on ne trouve pas, on efface la sélection.
        selectedCenter.setValue(null);
    }

    // Lance un rafraîchissement réseau en arrière-plan.
    public void refresh() {
        loading.setValue(true);

        io.execute(() -> {
            Result<Integer> res = refreshUseCase.execute();

            // Revient sur le thread principal via postValue.
            if (res instanceof Result.Success) {
                Integer count = ((Result.Success<Integer>) res).getData();
                toastMessage.postValue("Mise à jour : " + count + " centres");
            } else if (res instanceof Result.Error) {
                Throwable err = ((Result.Error<Integer>) res).getError();
                toastMessage.postValue("Hors-ligne ou erreur : " + err.getMessage());
            }

            loading.postValue(false);
        });
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        // Ferme l'exécuteur pour éviter les fuites.
        io.shutdown();
    }
}

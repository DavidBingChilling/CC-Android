package com.example.dawanlocations.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;

import com.example.dawanlocations.data.local.AppDatabase;
import com.example.dawanlocations.data.local.LocationDao;
import com.example.dawanlocations.data.local.LocationEntity;
import com.example.dawanlocations.data.remote.LocationApi;
import com.example.dawanlocations.data.remote.LocationDto;
import com.example.dawanlocations.data.remote.RetrofitProvider;
import com.example.dawanlocations.domain.model.LocationCenter;
import com.example.dawanlocations.domain.repository.LocationRepository;
import com.example.dawanlocations.utils.Result;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Response;

/**
 * Implémentation : combine réseau + SQLite.
 */
public class LocationRepositoryImpl implements LocationRepository {

    private final LocationDao dao;
    private final LocationApi api;

    // Construit le repository à partir du contexte (base locale) + Retrofit.
    public LocationRepositoryImpl(Context context) {
        this.dao = AppDatabase.getInstance(context).locationDao();
        this.api = RetrofitProvider.api();
    }

    @Override
    public LiveData<List<LocationCenter>> observeCenters() {
        // Transforme les entités SQLite en modèle métier.
        return Transformations.map(dao.observeAll(), entities -> {
            List<LocationCenter> out = new ArrayList<>();
            if (entities != null) {
                for (LocationEntity e : entities) {
                    out.add(LocationMappers.entityToDomain(e));
                }
            }
            return out;
        });
    }

    @Override
    public Result<Integer> refreshCenters() {
        try {
            // Appel réseau synchrone (exécuté dans un thread dédié côté ViewModel).
            Response<List<LocationDto>> resp = api.getLocations().execute();

            if (!resp.isSuccessful() || resp.body() == null) {
                return new Result.Error<>(new IOException("Réponse HTTP invalide : " + resp.code()));
            }

            List<LocationDto> dtos = resp.body();
            List<LocationEntity> entities = new ArrayList<>();

            // Convertit chaque DTO en entity.
            for (LocationDto dto : dtos) {
                entities.add(LocationMappers.dtoToEntity(dto));
            }

            // Stratégie simple : on remplace le contenu complet.
            dao.clear();
            dao.insertAll(entities);

            // Renvoie le nombre d'éléments mis à jour.
            return new Result.Success<>(entities.size());

        } catch (Exception e) {
            // Gestion globale des exceptions : renvoie un Result.Error.
            return new Result.Error<>(e);
        }
    }
}

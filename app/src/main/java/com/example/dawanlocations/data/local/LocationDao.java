package com.example.dawanlocations.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

/**
 * DAO : requêtes SQL encapsulées.
 */
@Dao
public interface LocationDao {

    // Liste observable : l'UI se met à jour dès que la base change.
    @Query("SELECT * FROM locations ORDER BY name ASC")
    LiveData<List<LocationEntity>> observeAll();

    // Remplace les données si l'id existe déjà.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<LocationEntity> entities);

    // Supprime tout (utile avant une réinsertion complète).
    @Query("DELETE FROM locations")
    void clear();
}

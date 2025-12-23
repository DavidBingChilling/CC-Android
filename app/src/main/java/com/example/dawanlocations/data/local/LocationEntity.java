package com.example.dawanlocations.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entité SQLite (Room) : stockée sur le device pour le mode hors-ligne.
 */
@Entity(tableName = "locations")
public class LocationEntity {

    @PrimaryKey
    public long id;

    public String name;
    public String fullAddress;

    public double latitude;
    public double longitude;

    // Constructeur vide requis par Room.
    public LocationEntity() {}
}

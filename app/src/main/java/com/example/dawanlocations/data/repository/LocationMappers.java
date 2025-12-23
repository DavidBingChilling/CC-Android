package com.example.dawanlocations.data.repository;

import com.example.dawanlocations.data.local.LocationEntity;
import com.example.dawanlocations.data.remote.LocationDto;
import com.example.dawanlocations.domain.model.LocationCenter;

/**
 * Mappers : convertissent DTO/Entity <-> modèle métier.
 */
public class LocationMappers {

    // Convertit DTO réseau -> Entity SQLite.
    public static LocationEntity dtoToEntity(LocationDto dto) {
        LocationEntity e = new LocationEntity();

        // Id : si absent, on met 0 (mais normalement l'API fournit un id).
        e.id = dto.id != null ? dto.id : 0L;

        // Nom : fallback si null.
        e.name = dto.name != null ? dto.name : "Centre " + e.id;

        // Adresse : on essaye "address" puis "adresse".
        String addr = dto.address != null ? dto.address : dto.adresse;

        // Construit une adresse complète lisible.
        StringBuilder sb = new StringBuilder();
        if (addr != null && !addr.isBlank()) sb.append(addr.trim());
        if (dto.zipcode != null && !dto.zipcode.isBlank()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(dto.zipcode.trim());
        }
        if (dto.city != null && !dto.city.isBlank()) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(dto.city.trim());
        }
        e.fullAddress = sb.length() > 0 ? sb.toString() : "Adresse non disponible";

        // Coordonnées : fallback 0.0 si null.
        e.latitude = dto.latitude != null ? dto.latitude : 0.0;
        e.longitude = dto.longitude != null ? dto.longitude : 0.0;

        return e;
    }

    // Convertit Entity SQLite -> modèle métier.
    public static LocationCenter entityToDomain(LocationEntity e) {
        return new LocationCenter(
                e.id,
                e.name,
                e.fullAddress,
                e.latitude,
                e.longitude
        );
    }
}

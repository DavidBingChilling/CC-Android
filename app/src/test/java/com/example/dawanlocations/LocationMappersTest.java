package com.example.dawanlocations;

import com.example.dawanlocations.data.remote.LocationDto;
import com.example.dawanlocations.data.repository.LocationMappers;
import com.example.dawanlocations.data.local.LocationEntity;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Petit test unitaire : vérifie le mapping DTO -> Entity.
 */
public class LocationMappersTest {

    @Test
    public void dto_to_entity_builds_full_address() {
        LocationDto dto = new LocationDto();
        dto.id = 1L;
        dto.name = "Paris";
        dto.address = "10 rue Exemple";
        dto.zipcode = "75000";
        dto.city = "Paris";
        dto.latitude = 48.0;
        dto.longitude = 2.0;

        LocationEntity e = LocationMappers.dtoToEntity(dto);

        assertEquals(1L, e.id);
        assertTrue(e.fullAddress.contains("10 rue Exemple"));
        assertTrue(e.fullAddress.contains("75000"));
        assertTrue(e.fullAddress.contains("Paris"));
    }
}

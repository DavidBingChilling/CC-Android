package com.example.dawanlocations.domain.model;

/**
 * Modèle "métier" utilisé par l'UI.
 * Il est indépendant des DTO réseau et des entités SQLite.
 */
public class LocationCenter {

    private final long id;
    private final String name;
    private final String fullAddress;
    private final double latitude;
    private final double longitude;

    // Construit un centre de formation prêt à être affiché.
    public LocationCenter(long id, String name, String fullAddress, double latitude, double longitude) {
        this.id = id;
        this.name = name;
        this.fullAddress = fullAddress;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Identifiant unique du centre.
    public long getId() {
        return id;
    }

    // Nom du centre (ville / site).
    public String getName() {
        return name;
    }

    // Adresse complète "lisible" pour l'utilisateur.
    public String getFullAddress() {
        return fullAddress;
    }

    // Latitude pour placer l'épingle sur la carte.
    public double getLatitude() {
        return latitude;
    }

    // Longitude pour placer l'épingle sur la carte.
    public double getLongitude() {
        return longitude;
    }
}

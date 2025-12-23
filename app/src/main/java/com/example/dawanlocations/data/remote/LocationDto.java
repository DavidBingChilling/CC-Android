package com.example.dawanlocations.data.remote;

import com.google.gson.annotations.SerializedName;

/**
 * DTO réseau : structure la réponse JSON.
 * On reste tolérant : certains champs peuvent être null.
 */
public class LocationDto {

    @SerializedName("id")
    public Long id;

    @SerializedName("name")
    public String name;

    // Certains services utilisent "adresse" / "address" : on prévoit les deux.
    @SerializedName("address")
    public String address;

    @SerializedName("adresse")
    public String adresse;

    @SerializedName("zipcode")
    public String zipcode;

    @SerializedName("city")
    public String city;

    @SerializedName("latitude")
    public Double latitude;

    @SerializedName("longitude")
    public Double longitude;

    // Construit un DTO vide (Gson l'utilise).
    public LocationDto() {}
}

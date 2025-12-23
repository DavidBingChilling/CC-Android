package com.example.dawanlocations.data.remote;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

/**
 * Interface Retrofit : décrit les endpoints REST.
 */
public interface LocationApi {

    // Endpoint fourni dans l'énoncé : renvoie la liste des localisations.
    @GET("public/location/")
    Call<List<LocationDto>> getLocations();
}

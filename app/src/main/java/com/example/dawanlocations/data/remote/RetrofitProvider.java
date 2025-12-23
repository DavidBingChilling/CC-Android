package com.example.dawanlocations.data.remote;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Fabrique Retrofit centralisée.
 */
public class RetrofitProvider {

    private static final String BASE_URL = "https://dawan.org/";

    private static Retrofit retrofit;

    // Renvoie une instance Retrofit singleton.
    public static Retrofit get() {
        if (retrofit == null) {
            // Active les logs HTTP en debug (utile pour comprendre les erreurs).
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BASIC);

            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    // Renvoie l'API Retrofit.
    public static LocationApi api() {
        return get().create(LocationApi.class);
    }
}

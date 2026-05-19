package com.example.auth.api;

import android.content.Context;

import com.example.auth.TokenManager;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ApiClient {

    public static final String BASE_URL = "https://fastapi-auth-and-user-management-production-32ec.up.railway.app";
    public static final MediaType JSON  = MediaType.get("application/json; charset=utf-8");

    private static OkHttpClient instance;
    private static Context appContext;

    /** Llamar una sola vez desde AuthApplication.onCreate() */
    public static void init(Context ctx) {
        appContext = ctx.getApplicationContext();
    }

    public static OkHttpClient get() {
        if (instance == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();

            // Interceptor reactivo: si Railway devuelve 401, intenta renovar el token
            // y reintenta la request original de forma transparente
            if (appContext != null) {
                builder.authenticator((route, response) -> {
                    // Evitar bucle infinito: si ya reintentamos una vez, rendirse
                    if (responseCount(response) >= 2) return null;

                    TokenManager tm = TokenManager.getInstance(appContext);
                    String newToken = tm.refreshSync();
                    if (newToken == null) return null; // refresh falló → ir a login

                    return response.request().newBuilder()
                            .header("Authorization", "Bearer " + newToken)
                            .build();
                });
            }

            instance = builder.build();
        }
        return instance;
    }

    private static int responseCount(Response response) {
        int count = 1;
        while ((response = response.priorResponse()) != null) count++;
        return count;
    }
}

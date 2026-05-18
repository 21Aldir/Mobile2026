package com.example.auth.api;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;

public class ApiClient {

    public static final String BASE_URL = "https://fastapi-auth-and-user-management-production-32ec.up.railway.app";
    public static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    private static OkHttpClient instance;

    public static OkHttpClient get() {
        if (instance == null) {
            instance = new OkHttpClient();
        }
        return instance;
    }
}

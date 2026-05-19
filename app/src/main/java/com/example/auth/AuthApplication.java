package com.example.auth;

import android.app.Application;

import com.example.auth.api.ApiClient;

public class AuthApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        // Inyecta el contexto en ApiClient una sola vez al arrancar el proceso
        ApiClient.init(this);
    }
}

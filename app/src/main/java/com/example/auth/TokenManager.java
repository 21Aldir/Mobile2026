package com.example.auth;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.auth.api.AuthApi;
import com.example.auth.model.TokenResponse;

public class TokenManager {

    private static final String PREFS          = "auth_prefs";
    private static final String KEY_ACCESS     = "access_token";
    private static final String KEY_REFRESH    = "refresh_token";
    private static final String KEY_EXPIRY     = "token_expiry_ms";
    private static final String KEY_IS_GOOGLE  = "is_google";
    private static final String KEY_USER_NAME  = "user_name";
    private static final String KEY_USER_EMAIL = "user_email";
    // Renovar 60 segundos antes de que expire para evitar carreras
    private static final long   BUFFER_MS  = 60_000L;

    private static TokenManager instance;
    private final SharedPreferences prefs;

    private TokenManager(Context ctx) {
        prefs = ctx.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static synchronized TokenManager getInstance(Context ctx) {
        if (instance == null) instance = new TokenManager(ctx);
        return instance;
    }

    // ── Guardar ──────────────────────────────────────────────────────────────

    public void saveTokens(TokenResponse t) {
        long expiryMs = System.currentTimeMillis() + (t.expiresIn * 1000L);
        prefs.edit()
            .putString(KEY_ACCESS, t.accessToken)
            .putString(KEY_REFRESH, t.refreshToken)
            .putLong(KEY_EXPIRY, expiryMs)
            .apply();
    }

    public void saveGoogleSession(String name, String email) {
        prefs.edit()
            .putBoolean(KEY_IS_GOOGLE, true)
            .putString(KEY_USER_NAME, name)
            .putString(KEY_USER_EMAIL, email)
            .apply();
    }

    public void saveUserInfo(String name, String email) {
        prefs.edit()
            .putString(KEY_USER_NAME, name)
            .putString(KEY_USER_EMAIL, email)
            .apply();
    }

    public String getUserName()    { return prefs.getString(KEY_USER_NAME, null); }
    public String getUserEmail()   { return prefs.getString(KEY_USER_EMAIL, null); }
    public boolean isGoogleSession() { return prefs.getBoolean(KEY_IS_GOOGLE, false); }

    public void clearTokens() {
        prefs.edit()
            .remove(KEY_ACCESS)
            .remove(KEY_REFRESH)
            .remove(KEY_EXPIRY)
            .remove(KEY_IS_GOOGLE)
            .remove(KEY_USER_NAME)
            .remove(KEY_USER_EMAIL)
            .apply();
    }

    // ── Leer ─────────────────────────────────────────────────────────────────

    public String getAccessToken()  { return prefs.getString(KEY_ACCESS, null);  }
    public String getRefreshToken() { return prefs.getString(KEY_REFRESH, null); }

    public boolean hasSession() {
        return getAccessToken() != null || prefs.getBoolean(KEY_IS_GOOGLE, false);
    }

    public boolean isExpired() {
        long expiry = prefs.getLong(KEY_EXPIRY, 0);
        if (expiry == 0) return true; // nunca se guardó un expiry → tratar como expirado
        return System.currentTimeMillis() >= (expiry - BUFFER_MS);
    }

    // ── Obtener token válido (renovando si hace falta) ────────────────────────

    /**
     * Llama onToken(accessToken) si hay un token válido listo para usar.
     * Llama onExpired() si el refresh falló o no hay sesión → la app debe ir a Login.
     */
    public void getValidToken(TokenCallback callback) {
        if (!isExpired()) {
            callback.onToken(getAccessToken());
            return;
        }

        String refreshToken = getRefreshToken();
        if (refreshToken == null) {
            callback.onExpired();
            return;
        }

        AuthApi.refresh(refreshToken, new AuthApi.AuthCallback() {
            @Override
            public void onSuccess(TokenResponse t) {
                saveTokens(t);
                callback.onToken(t.accessToken);
            }

            @Override
            public void onFailure(String error) {
                clearTokens(); // refresh inválido → forzar login
                callback.onExpired();
            }
        });
    }

    /**
     * Versión SÍNCRONA para el OkHttp Authenticator (corre en hilo de red).
     * Devuelve el nuevo access_token o null si el refresh falló.
     */
    public String refreshSync() {
        String refreshToken = getRefreshToken();
        if (refreshToken == null) return null;

        TokenResponse[] result = new TokenResponse[1];
        Object lock = new Object();

        AuthApi.refresh(refreshToken, new AuthApi.AuthCallback() {
            @Override
            public void onSuccess(TokenResponse t) {
                result[0] = t;
                synchronized (lock) { lock.notifyAll(); }
            }

            @Override
            public void onFailure(String error) {
                synchronized (lock) { lock.notifyAll(); }
            }
        });

        synchronized (lock) {
            try { lock.wait(10_000); } catch (InterruptedException ignored) {}
        }

        if (result[0] != null) {
            saveTokens(result[0]);
            return result[0].accessToken;
        }
        clearTokens();
        return null;
    }

    // ── Callback ─────────────────────────────────────────────────────────────

    public interface TokenCallback {
        void onToken(String accessToken);
        void onExpired();
    }
}

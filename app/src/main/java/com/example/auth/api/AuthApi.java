package com.example.auth.api;

import com.example.auth.model.LoginRequest;
import com.example.auth.model.RegisterRequest;
import com.example.auth.model.TokenResponse;
import com.example.auth.model.UserProfile;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class AuthApi {

    public interface AuthCallback {
        void onSuccess(TokenResponse token);
        void onFailure(String error);
    }

    public interface ProfileCallback {
        void onSuccess(UserProfile profile);
        void onFailure(String error);
    }

    public static void getProfile(String accessToken, ProfileCallback callback) {
        Request request = new Request.Builder()
                .url(ApiClient.BASE_URL + "/api/users/me")
                .get()
                .addHeader("Authorization", "Bearer " + accessToken)
                .build();

        ApiClient.get().newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onFailure("Error de red: " + e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String body = response.body() != null ? response.body().string() : "";
                if (response.isSuccessful()) {
                    try {
                        JSONObject json = new JSONObject(body);
                        callback.onSuccess(new UserProfile(
                            json.getInt("id"),
                            json.getString("email"),
                            json.getString("username"),
                            json.getString("full_name"),
                            json.getBoolean("is_active"),
                            json.getBoolean("is_admin"),
                            json.getString("created_at")
                        ));
                    } catch (JSONException e) {
                        callback.onFailure("Error al leer el perfil");
                    }
                } else {
                    callback.onFailure("Error " + response.code() + ": " + body);
                }
            }
        });
    }

    public static void refresh(String refreshToken, AuthCallback callback) {
        JSONObject body = new JSONObject();
        try {
            body.put("refresh_token", refreshToken);
        } catch (JSONException e) {
            callback.onFailure("Error al armar los datos");
            return;
        }

        Request request = new Request.Builder()
                .url(ApiClient.BASE_URL + "/api/auth/refresh")
                .post(RequestBody.create(body.toString(), ApiClient.JSON))
                .build();

        ApiClient.get().newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onFailure("Error de red: " + e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String responseBody = response.body() != null ? response.body().string() : "";
                if (response.isSuccessful()) {
                    try {
                        JSONObject json = new JSONObject(responseBody);
                        callback.onSuccess(new TokenResponse(
                            json.getString("access_token"),
                            json.getString("refresh_token"),
                            json.getString("token_type"),
                            json.getInt("expires_in")
                        ));
                    } catch (JSONException e) {
                        callback.onFailure("Error al leer el nuevo token");
                    }
                } else {
                    callback.onFailure("Refresh inválido: " + response.code());
                }
            }
        });
    }

    public static void login(LoginRequest req, AuthCallback callback) {
        JSONObject body = new JSONObject();
        try {
            body.put("login", req.login);
            body.put("password", req.password);
        } catch (JSONException e) {
            callback.onFailure("Error al armar los datos");
            return;
        }

        Request request = new Request.Builder()
                .url(ApiClient.BASE_URL + "/api/auth/login")
                .post(RequestBody.create(body.toString(), ApiClient.JSON))
                .build();

        ApiClient.get().newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onFailure("Error de red: " + e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String responseBody = response.body() != null ? response.body().string() : "";
                if (response.isSuccessful()) {
                    try {
                        JSONObject json = new JSONObject(responseBody);
                        callback.onSuccess(new TokenResponse(
                            json.getString("access_token"),
                            json.getString("refresh_token"),
                            json.getString("token_type"),
                            json.getInt("expires_in")
                        ));
                    } catch (JSONException e) {
                        callback.onFailure("Error al leer la respuesta");
                    }
                } else {
                    callback.onFailure("Error " + response.code() + ": " + responseBody);
                }
            }
        });
    }

    public static void register(RegisterRequest req, AuthCallback callback) {
        JSONObject body = new JSONObject();
        try {
            body.put("email", req.email);
            body.put("username", req.username);
            body.put("full_name", req.full_name);
            body.put("password", req.password);
        } catch (JSONException e) {
            callback.onFailure("Error al armar los datos");
            return;
        }

        Request request = new Request.Builder()
                .url(ApiClient.BASE_URL + "/api/auth/register")
                .post(RequestBody.create(body.toString(), ApiClient.JSON))
                .build();

        ApiClient.get().newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onFailure("Error de red: " + e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                String responseBody = response.body() != null ? response.body().string() : "";
                if (response.isSuccessful()) {
                    try {
                        JSONObject json = new JSONObject(responseBody);
                        callback.onSuccess(new TokenResponse(
                            json.getString("access_token"),
                            json.getString("refresh_token"),
                            json.getString("token_type"),
                            json.getInt("expires_in")
                        ));
                    } catch (JSONException e) {
                        callback.onFailure("Error al leer la respuesta");
                    }
                } else {
                    callback.onFailure("Error " + response.code() + ": " + responseBody);
                }
            }
        });
    }
}

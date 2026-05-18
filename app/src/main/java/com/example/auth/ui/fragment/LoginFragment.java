package com.example.auth.ui.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.auth.R;
import com.example.auth.api.AuthApi;
import com.example.auth.database.AppDatabase;
import com.example.auth.model.LoginRequest;
import com.example.auth.model.TokenResponse;
import com.example.auth.model.User;
import com.example.auth.model.UserProfile;

import java.util.concurrent.Executors;

public class LoginFragment extends Fragment {

    private EditText etUsername, etPassword;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        etUsername = view.findViewById(R.id.etUsername);
        etPassword = view.findViewById(R.id.etPassword);

        Button btnLogin = view.findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> login());
    }

    private void login() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        AuthApi.login(new LoginRequest(username, password), new AuthApi.AuthCallback() {
            @Override
            public void onSuccess(TokenResponse token) {
                SharedPreferences prefs = requireContext()
                    .getSharedPreferences("auth", Context.MODE_PRIVATE);
                prefs.edit()
                    .putString("access_token", token.accessToken)
                    .putString("refresh_token", token.refreshToken)
                    .apply();

                AuthApi.getProfile(token.accessToken, new AuthApi.ProfileCallback() {
                    @Override
                    public void onSuccess(UserProfile profile) {
                        saveUserToRoom(profile, password);
                        requireActivity().runOnUiThread(() ->
                            Toast.makeText(requireContext(),
                                "¡Bienvenido, " + profile.username + "!", Toast.LENGTH_LONG).show()
                        );
                    }

                    @Override
                    public void onFailure(String error) {
                        requireActivity().runOnUiThread(() ->
                            Toast.makeText(requireContext(),
                                "¡Inicio de sesión exitoso!", Toast.LENGTH_LONG).show()
                        );
                    }
                });
            }

            @Override
            public void onFailure(String error) {
                requireActivity().runOnUiThread(() ->
                    Toast.makeText(requireContext(), error, Toast.LENGTH_LONG).show()
                );
            }
        });
    }

    private void saveUserToRoom(UserProfile profile, String password) {
        User user = new User();
        user.serverId  = profile.serverId;
        user.fullName  = profile.fullName;
        user.email     = profile.email;
        user.correo    = profile.email;
        user.username  = profile.username;
        user.password  = password;
        user.isActive  = profile.isActive;
        user.isAdmin   = profile.isAdmin;
        user.createdAt = profile.createdAt;

        Executors.newSingleThreadExecutor().execute(() ->
            AppDatabase.getInstance(requireContext()).userDao().insert(user)
        );
    }
}

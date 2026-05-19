package com.example.auth.ui.fragment;

import android.content.Context;
import android.content.Intent;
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

import com.example.auth.LoginActivity;
import com.example.auth.R;
import com.example.auth.api.AuthApi;
import com.example.auth.database.AppDatabase;
import com.example.auth.model.RegisterRequest;
import com.example.auth.model.TokenResponse;
import com.example.auth.model.User;
import com.example.auth.model.UserProfile;

import java.util.concurrent.Executors;

public class RegisterFragment extends Fragment {

    private EditText etNombre, etApellidoPrimero, etApellidoSegundo;
    private EditText etEmail, etUsername, etPassword;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        etNombre          = view.findViewById(R.id.etNombre);
        etApellidoPrimero = view.findViewById(R.id.etApellidoPrimero);
        etApellidoSegundo = view.findViewById(R.id.etApellidoSegundo);
        etEmail           = view.findViewById(R.id.etEmail);
        etUsername        = view.findViewById(R.id.etUsername);
        etPassword        = view.findViewById(R.id.etPassword);

        Button btnRegister = view.findViewById(R.id.btnRegister);
        btnRegister.setOnClickListener(v -> register());
    }

    private void register() {
        String nombre          = etNombre.getText().toString().trim();
        String apellidoPrimero = etApellidoPrimero.getText().toString().trim();
        String apellidoSegundo = etApellidoSegundo.getText().toString().trim();
        String email           = etEmail.getText().toString().trim();
        String username        = etUsername.getText().toString().trim();
        String password        = etPassword.getText().toString().trim();

        if (nombre.isEmpty() || apellidoPrimero.isEmpty() || email.isEmpty()
                || username.isEmpty() || password.isEmpty()) {
            Toast.makeText(requireContext(), "Completa los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        String fullName = nombre + " " + apellidoPrimero
                + (apellidoSegundo.isEmpty() ? "" : " " + apellidoSegundo);

        AuthApi.register(new RegisterRequest(email, username, fullName, password), new AuthApi.AuthCallback() {
            @Override
            public void onSuccess(TokenResponse token) {
                if (!isAdded()) return;

                AuthApi.getProfile(token.accessToken, new AuthApi.ProfileCallback() {
                    @Override
                    public void onSuccess(UserProfile profile) {
                        User user = new User();
                        user.serverId        = profile.serverId;
                        user.nombre          = nombre;
                        user.apellidoPrimero = apellidoPrimero;
                        user.apellidoSegundo = apellidoSegundo;
                        user.fullName        = profile.fullName;
                        user.email           = profile.email;
                        user.correo          = profile.email;
                        user.username        = profile.username;
                        user.password        = password;
                        user.isActive        = profile.isActive;
                        user.isAdmin         = profile.isAdmin;
                        user.createdAt       = profile.createdAt;

                        Context context = getContext();
                        if (context != null) {
                            Executors.newSingleThreadExecutor().execute(() ->
                                AppDatabase.getInstance(context).userDao().insert(user)
                            );
                        }

                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                Toast.makeText(getContext(),
                                    "Registro exitoso. ¡Ya puedes iniciar sesión!", Toast.LENGTH_LONG).show();
                                startActivity(new Intent(getContext(), LoginActivity.class));
                                getActivity().finish();
                            });
                        }
                    }

                    @Override
                    public void onFailure(String error) {
                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() -> {
                                Toast.makeText(getContext(),
                                    "Registro exitoso. ¡Ya puedes iniciar sesión!", Toast.LENGTH_LONG).show();
                                startActivity(new Intent(getContext(), LoginActivity.class));
                                getActivity().finish();
                            });
                        }
                    }
                });
            }

            @Override
            public void onFailure(String error) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), error, Toast.LENGTH_LONG).show()
                    );
                }
            }
        });
    }
}

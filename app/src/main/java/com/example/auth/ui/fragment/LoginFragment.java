package com.example.auth.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.auth.R;
import com.example.auth.TokenManager;
import com.example.auth.api.AuthApi;
import com.example.auth.database.AppDatabase;
import com.example.auth.model.LoginRequest;
import com.example.auth.model.TokenResponse;
import com.example.auth.model.User;
import com.example.auth.model.UserProfile;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;

import java.util.concurrent.Executors;

public class LoginFragment extends Fragment {

    private EditText etUsername, etPassword;
    private GoogleSignInClient googleSignInClient;
    private ActivityResultLauncher<Intent> googleSignInLauncher;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .requestProfile()
                .build();

        googleSignInClient = GoogleSignIn.getClient(requireActivity(), gso);

        googleSignInLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(result.getData());
                    handleGoogleSignInResult(task);
                }
        );
    }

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

        view.findViewById(R.id.btnGoogleSignIn).setOnClickListener(v -> startGoogleSignIn());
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
                if (!isAdded()) return;

                Context context = getContext();
                if (context == null) return;

                // TokenManager guarda tokens + timestamp de expiración
                TokenManager.getInstance(context).saveTokens(token);

                AuthApi.getProfile(token.accessToken, new AuthApi.ProfileCallback() {
                    @Override
                    public void onSuccess(UserProfile profile) {
                        saveUserToRoom(profile, password);
                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() ->
                                Toast.makeText(getContext(),
                                    "¡Bienvenido, " + profile.username + "!", Toast.LENGTH_LONG).show()
                            );
                        }
                    }

                    @Override
                    public void onFailure(String error) {
                        if (getActivity() != null) {
                            getActivity().runOnUiThread(() ->
                                Toast.makeText(getContext(),
                                    "¡Inicio de sesión exitoso!", Toast.LENGTH_LONG).show()
                            );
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

    private void startGoogleSignIn() {
        GoogleSignInAccount account = GoogleSignIn.getLastSignedInAccount(requireActivity());
        if (account != null) {
            // Ya tiene sesión activa, reutilizarla
            saveGoogleUser(account);
            return;
        }
        googleSignInLauncher.launch(googleSignInClient.getSignInIntent());
    }

    private void handleGoogleSignInResult(Task<GoogleSignInAccount> completedTask) {
        try {
            GoogleSignInAccount account = completedTask.getResult(ApiException.class);
            saveGoogleUser(account);
        } catch (ApiException e) {
            String msg = e.getStatusCode() == 12501
                    ? "Inicio de sesión cancelado"
                    : "Error Google Sign-In: " + e.getStatusCode();
            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show();
        }
    }

    private void saveGoogleUser(GoogleSignInAccount account) {
        User user = new User();
        user.fullName  = account.getDisplayName();
        user.email     = account.getEmail();
        user.correo    = account.getEmail();
        user.username  = account.getEmail() != null
                ? account.getEmail().split("@")[0]
                : account.getId();
        user.isActive  = true;
        user.isAdmin   = false;

        Context ctx = requireContext().getApplicationContext();
        Executors.newSingleThreadExecutor().execute(() -> {
            com.example.auth.database.UserDao dao = AppDatabase.getInstance(ctx).userDao();
            if (dao.findByEmail(user.email) == null) {
                dao.insert(user);
            }
        });

        TokenManager.getInstance(ctx).saveGoogleSession(
                account.getDisplayName(), account.getEmail());

        if (getActivity() != null) {
            Intent intent = new Intent(getActivity(), com.example.auth.MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        }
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

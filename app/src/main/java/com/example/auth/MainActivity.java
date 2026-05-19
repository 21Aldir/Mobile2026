package com.example.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.auth.database.AppDatabase;
import com.example.auth.model.User;
import com.example.auth.ui.adapter.GenericAdapter;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

import java.util.List;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private GenericAdapter<User> adapter;
    private TextView tvUserCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvUserCount = findViewById(R.id.tvUserCount);

        setupHeader();
        removeDuplicateUsers();
        setupRecyclerView();

        findViewById(R.id.btnGoRegister).setOnClickListener(v ->
            startActivity(new Intent(this, RegisterActivity.class))
        );
    }

    private void setupHeader() {
        TokenManager tm = TokenManager.getInstance(this);
        TextView tvUserName  = findViewById(R.id.tvUserName);
        TextView tvUserEmail = findViewById(R.id.tvUserEmail);
        ImageButton btnLogout = findViewById(R.id.btnLogout);

        String name  = tm.getUserName();
        String email = tm.getUserEmail();

        if (name != null)  tvUserName.setText(name);
        if (email != null) tvUserEmail.setText(email);

        btnLogout.setOnClickListener(v -> logout());
    }

    private void logout() {
        TokenManager tm = TokenManager.getInstance(this);
        if (tm.isGoogleSession()) {
            GoogleSignIn.getClient(this,
                new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).build()
            ).signOut();
        }
        tm.clearTokens();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUsers();
    }

    private void removeDuplicateUsers() {
        Executors.newSingleThreadExecutor().execute(() -> {
            com.example.auth.database.UserDao dao = AppDatabase.getInstance(this).userDao();
            List<User> all = dao.getAll();
            java.util.Set<String> seen = new java.util.HashSet<>();
            for (User u : all) {
                String key = u.email != null ? u.email : String.valueOf(u.id);
                if (!seen.add(key)) {
                    dao.delete(u);
                }
            }
        });
    }

    private void setupRecyclerView() {
        RecyclerView rvUsers = findViewById(R.id.rvUsers);
        rvUsers.setLayoutManager(new LinearLayoutManager(this));

        adapter = new GenericAdapter<>(R.layout.item_user, (view, user) -> {
            TextView tvAvatar   = view.findViewById(R.id.tvAvatar);
            TextView tvNombre   = view.findViewById(R.id.tvNombre);
            TextView tvUsername = view.findViewById(R.id.tvUsername);
            TextView tvEmail    = view.findViewById(R.id.tvEmail);

            String nombre = user.fullName != null ? user.fullName : user.nombre;
            tvNombre.setText(nombre);
            tvUsername.setText("@" + user.username);
            tvEmail.setText(user.email);
            tvAvatar.setText(nombre != null && !nombre.isEmpty()
                    ? String.valueOf(nombre.charAt(0)).toUpperCase() : "?");
        });

        rvUsers.setAdapter(adapter);
    }

    private void loadUsers() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<User> users = AppDatabase.getInstance(this).userDao().getAll();
            runOnUiThread(() -> {
                adapter.submitList(users);
                int count = users.size();
                tvUserCount.setText(count + " usuario" + (count != 1 ? "s" : ""));
            });
        });
    }
}

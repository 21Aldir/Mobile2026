package com.example.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.auth.database.AppDatabase;
import com.example.auth.model.User;
import com.example.auth.ui.adapter.GenericAdapter;

import java.util.List;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private GenericAdapter<User> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnGoRegister = findViewById(R.id.btnGoRegister);
        Button btnGoLogin    = findViewById(R.id.btnGoLogin);

        // Navegar a la pantalla de registro
        btnGoRegister.setOnClickListener(v ->
            startActivity(new Intent(this, RegisterActivity.class))
        );

        // Navegar a la pantalla de login
        btnGoLogin.setOnClickListener(v ->
            startActivity(new Intent(this, LoginActivity.class))
        );

        setupRecyclerView();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUsers();
    }

    private void setupRecyclerView() {
        RecyclerView rvUsers = findViewById(R.id.rvUsers);
        rvUsers.setLayoutManager(new LinearLayoutManager(this));

        adapter = new GenericAdapter<>(R.layout.item_user, (view, user) -> {
            TextView tvNombre   = view.findViewById(R.id.tvNombre);
            TextView tvUsername = view.findViewById(R.id.tvUsername);
            TextView tvEmail    = view.findViewById(R.id.tvEmail);

            tvNombre.setText(user.fullName != null ? user.fullName : user.nombre);
            tvUsername.setText("@" + user.username);
            tvEmail.setText(user.email);
        });

        rvUsers.setAdapter(adapter);
    }

    private void loadUsers() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<User> users = AppDatabase.getInstance(this).userDao().getAll();
            runOnUiThread(() -> adapter.submitList(users));
        });
    }
}

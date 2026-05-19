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
    private TextView tvTotalUsers;
    private TextView tvUserCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTotalUsers = findViewById(R.id.tvTotalUsers);
        tvUserCount  = findViewById(R.id.tvUserCount);

        Button btnGoRegister = findViewById(R.id.btnGoRegister);
        Button btnGoLogin    = findViewById(R.id.btnGoLogin);

        btnGoRegister.setOnClickListener(v ->
            startActivity(new Intent(this, RegisterActivity.class))
        );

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
                tvTotalUsers.setText(count + " usuario" + (count != 1 ? "s" : "") + " registrado" + (count != 1 ? "s" : ""));
                tvUserCount.setText(String.valueOf(count));
            });
        });
    }
}

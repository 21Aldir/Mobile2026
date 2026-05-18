package com.example.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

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
    }
}

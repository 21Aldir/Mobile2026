package com.example.auth;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        LottieAnimationView lottieView = findViewById(R.id.lottieView);
        TextView tvAppName  = findViewById(R.id.tvAppName);
        TextView tvTagline  = findViewById(R.id.tvTagline);
        ProgressBar progress = findViewById(R.id.progressBar);

        // Fade-in del texto al 50 % de la animación (frame ~45 de 90 = 1.5 s)
        lottieView.addAnimatorUpdateListener(animation -> {
            float progress2 = animation.getAnimatedFraction();
            if (progress2 >= 0.5f && tvAppName.getAlpha() == 0f) {
                fadeInViews(tvAppName, tvTagline);
            }
        });

        // Al terminar la animación Lottie, mostrar progress y navegar
        lottieView.addAnimatorListener(new android.animation.Animator.AnimatorListener() {
            @Override public void onAnimationStart(android.animation.Animator a) {}
            @Override public void onAnimationCancel(android.animation.Animator a) {}
            @Override public void onAnimationRepeat(android.animation.Animator a) {}

            @Override
            public void onAnimationEnd(android.animation.Animator a) {
                progress.setVisibility(View.VISIBLE);
                lottieView.postDelayed(() -> navigateNext(), 600);
            }
        });
    }

    private void fadeInViews(View... views) {
        AnimatorSet set = new AnimatorSet();
        android.animation.Animator[] anims = new android.animation.Animator[views.length];
        for (int i = 0; i < views.length; i++) {
            anims[i] = ObjectAnimator.ofFloat(views[i], "alpha", 0f, 1f).setDuration(500);
        }
        set.playTogether(anims);
        set.start();
    }

    private void navigateNext() {
        TokenManager tm = TokenManager.getInstance(this);

        if (!tm.hasSession()) {
            // No hay ningún token guardado → primera vez o cerró sesión
            goTo(LoginActivity.class);
            return;
        }

        // Hay sesión: pide un token válido (renueva si expiró)
        tm.getValidToken(new TokenManager.TokenCallback() {
            @Override
            public void onToken(String accessToken) {
                goTo(MainActivity.class);
            }

            @Override
            public void onExpired() {
                // Refresh falló → pedir login de nuevo
                goTo(LoginActivity.class);
            }
        });
    }

    private void goTo(Class<?> destination) {
        Intent intent = new Intent(this, destination);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}

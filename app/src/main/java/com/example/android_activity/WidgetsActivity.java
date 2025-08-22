package com.example.android_activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.TextClock;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WidgetsActivity extends AppCompatActivity {

    SeekBar seekBarValor;
    TextClock textClockHora;
    RatingBar ratingBarPuntuacion;
    ProgressBar progressBar;
    Button btnRegresar3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_widgets);

        // Referencias
        seekBarValor = findViewById(R.id.seekBarValor);
        textClockHora = findViewById(R.id.textClockHora);
        ratingBarPuntuacion = findViewById(R.id.ratingBarPuntuacion);
        progressBar = findViewById(R.id.progressBar);
        btnRegresar3 = findViewById(R.id.btnRegresar3);

        // SeekBar → actualizar ProgressBar y mostrar valor al soltar
        seekBarValor.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                progressBar.setProgress(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Toast.makeText(WidgetsActivity.this, "Valor SeekBar: " + seekBar.getProgress(), Toast.LENGTH_SHORT).show();
            }
        });

        // RatingBar → mostrar calificación en Toast
        ratingBarPuntuacion.setOnRatingBarChangeListener((ratingBar, rating, fromUser) ->
                Toast.makeText(WidgetsActivity.this, "Calificación: " + rating, Toast.LENGTH_SHORT).show());

        // Botón regresar → vuelve a MainActivity
        btnRegresar3.setOnClickListener(v -> {
            Intent intent = new Intent(WidgetsActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // Ajuste de bordes para EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}

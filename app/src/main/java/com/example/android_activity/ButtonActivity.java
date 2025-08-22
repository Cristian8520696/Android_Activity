package com.example.android_activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ButtonActivity extends AppCompatActivity {
        Button btnNormal;
        ImageButton btnImagen;
        ToggleButton btnInterruptor;
        FloatingActionButton btnFlotante;
        Button btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_button);



        Button btnNormal = findViewById(R.id.btnNormal);
        ImageButton btnImagen = findViewById(R.id.btnImagen);
        ToggleButton btnInterruptor = findViewById(R.id.btnInterruptor);
        FloatingActionButton btnFlotante = findViewById(R.id.btnFlotante);
        Button btnRegresar = findViewById(R.id.btnRegresar);

        btnNormal.setOnClickListener(v -> btnNormal.setText("¡Me presionaste!"));
        btnImagen.setOnClickListener(v -> btnImagen.setImageResource(android.R.drawable.ic_menu_gallery));
        btnInterruptor.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                btnInterruptor.setText("Encendido");
            } else {
                btnInterruptor.setText("Apagado");
            }
        });
        btnFlotante.setOnClickListener(v -> btnFlotante.setImageResource(android.R.drawable.ic_menu_send));

        // Botón para regresar al menú principal
        btnRegresar.setOnClickListener(v -> {
            Intent intent = new Intent(ButtonActivity.this, MainActivity.class);
            startActivity(intent);

        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
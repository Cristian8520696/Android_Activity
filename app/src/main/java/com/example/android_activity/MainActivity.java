package com.example.android_activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Botón para ir a la actividad de Botones
        Button btnBotones = findViewById(R.id.btnBotones);
        btnBotones.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ButtonActivity.class);
                startActivity(intent);
            }
        });

        // Botón para ir a la actividad de TextViews
        Button btnTextViews = findViewById(R.id.btnTexto);
        btnTextViews.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TextViewsActivity.class);
                startActivity(intent);
            }
        });
        // Botón para ir a la actividad de Widgets
        Button btnWidgets = findViewById(R.id.btnWidgets);
        btnWidgets.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WidgetsActivity.class);
            startActivity(intent);
        });

    }
}

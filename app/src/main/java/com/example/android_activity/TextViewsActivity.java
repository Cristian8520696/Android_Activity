package com.example.android_activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TextViewsActivity extends AppCompatActivity {
    TextView txtTexto;
    EditText txtnombre;
    AutoCompleteTextView txtAutoCompleta;
    CheckedTextView txtCheked;
    Button btnRegresar2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_text_views);

        // Vincular vistas
        txtTexto = findViewById(R.id.txtTexto);
        txtnombre = findViewById(R.id.txtnombre);
        txtAutoCompleta = findViewById(R.id.txtAutoCompleta);
        txtCheked = findViewById(R.id.txtCheked);
        btnRegresar2 = findViewById(R.id.btnRegresar2);

        // Funcionalidad de cada vista:

        // 1. TextView → cambia el texto al tocarlo
        txtTexto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtTexto.setText("¡Hola, pon tu nombre abajo y despues pon tu país!");
            }
        });

        // 2. EditText → muestra lo escrito al perder foco
        txtnombre.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus) {
                    String texto = txtnombre.getText().toString();
                    Toast.makeText(TextViewsActivity.this, "Hola " + texto, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 3. AutoCompleteTextView → sugerencias de ejemplo
        String[] sugerencias = {"Guatemala", "El Salvador", "Honduras", "Nicaragua", "Costa Rica", "Panamá"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, sugerencias);
        txtAutoCompleta.setAdapter(adapter);

        // 4. CheckedTextView → alterna marcado/no marcado
        txtCheked.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtCheked.toggle();
                if (txtCheked.isChecked()) {
                    Toast.makeText(TextViewsActivity.this, "CheckedTextView marcado ✅", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(TextViewsActivity.this, "CheckedTextView desmarcado ❌", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Botón regresar al menú principal
        btnRegresar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TextViewsActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Ajuste de márgenes del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}

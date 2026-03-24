package com.example.cambiojava;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextCantidad;
    private RadioButton radioDolares;
    private RadioButton radioSoles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar vistas
        editTextCantidad = findViewById(R.id.editTextText);
        radioDolares = findViewById(R.id.radio0);
        radioSoles = findViewById(R.id.radio1);
    }

    private void convertirMoneda() {
        String cantidadTexto = editTextCantidad.getText().toString().trim();

        // Validación
        if (cantidadTexto.isEmpty()) {
            mostrarError("Ingresa una cantidad");
            return;
        }

        float cantidad;
        try {
            cantidad = Float.parseFloat(cantidadTexto);
        } catch (Exception e) {
            mostrarError("Ingresa un número válido mayor a 0");
            return;
        }

        if (cantidad <= 0) {
            mostrarError("Ingresa un número válido mayor a 0");
            return;
        }

        // Conversión
        if (radioDolares.isChecked()) {
            float soles = convierteDolaresASoles(cantidad);
            mostrarResultado(String.format("%.2f dólares = %.2f soles", cantidad, soles));

            // Alternar selección
            radioDolares.setChecked(false);
            radioSoles.setChecked(true);

        } else if (radioSoles.isChecked()) {
            float dolares = convierteSolesADolares(cantidad);
            mostrarResultado(String.format("%.2f soles = %.2f dólares", cantidad, dolares));

            // Alternar selección
            radioSoles.setChecked(false);
            radioDolares.setChecked(true);

        } else {
            mostrarError("Selecciona una moneda para convertir");
        }
    }

    // Método para el botón (onClick en XML)
    public void miClicManejador(View view) {
        if (view.getId() == R.id.bntConvertir) {
            convertirMoneda();
        }
    }

    // Funciones de conversión
    private float convierteDolaresASoles(float dolares) {
        float tipoCambio = 3.65f;
        return dolares * tipoCambio;
    }

    private float convierteSolesADolares(float soles) {
        float tipoCambio = 3.47f;
        return soles / tipoCambio;
    }

    // Mensajes
    private void mostrarError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        editTextCantidad.requestFocus();
    }

    private void mostrarResultado(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }
}
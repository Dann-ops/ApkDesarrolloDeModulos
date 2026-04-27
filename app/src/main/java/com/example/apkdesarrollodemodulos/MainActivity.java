package com.example.apkdesarrollodemodulos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editCodigo, editNombre, editCategoria, editPrecio, editStockActual, editStockMinimo;
    Button btnRegistrar;

    // Variables para control de edición
    private boolean esEdicion = false;
    private int posicionEditar = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editCodigo = findViewById(R.id.editCodigo);
        editNombre = findViewById(R.id.editNombre);
        editCategoria = findViewById(R.id.editCategoria);
        editPrecio = findViewById(R.id.editPrecio);
        editStockActual = findViewById(R.id.editStockActual);
        editStockMinimo = findViewById(R.id.editStockMinimo);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        // --- LÓGICA PARA RECIBIR DATOS DE EDICIÓN ---
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.getBoolean("esEdicion")) {
            esEdicion = true;
            posicionEditar = extras.getInt("posicion");

            editNombre.setText(extras.getString("nombre"));
            editCategoria.setText(extras.getString("categoria"));
            editStockActual.setText(String.valueOf(extras.getInt("stockActual")));
            editStockMinimo.setText(String.valueOf(extras.getInt("stockMinimo")));

            btnRegistrar.setText("ACTUALIZAR PRODUCTO");
        }

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarEnInventario();
            }
        });
    }

    private void registrarEnInventario() {
        try {
            String nom = editNombre.getText().toString().trim();
            String cat = editCategoria.getText().toString().trim();
            String actStr = editStockActual.getText().toString().trim();
            String minStr = editStockMinimo.getText().toString().trim();

            if (nom.isEmpty() || cat.isEmpty() || actStr.isEmpty() || minStr.isEmpty()) {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            int actual = Integer.parseInt(actStr);
            int minimo = Integer.parseInt(minStr);

            if (esEdicion) {
                // ACTUALIZAR PRODUCTO EXISTENTE
                Producto p = InventarioData.getInstance().getListaProductos().get(posicionEditar);
                p.setNombre(nom);
                p.setCategoria(cat);
                p.setStockActual(actual);
                p.setStockMinimo(minimo);

                Toast.makeText(this, "Producto actualizado con éxito", Toast.LENGTH_SHORT).show();
                finish(); // Cerramos la pantalla para volver a la lista
            } else {
                // CREAR PRODUCTO NUEVO
                Producto nuevo = new Producto(nom, cat, actual, minimo);
                InventarioData.getInstance().getListaProductos().add(nuevo);

                if (actual <= minimo) {
                    Toast.makeText(this, "¡ALERTA BAJO STOCK! " + nom + " guardado.", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, nom + " registrado con éxito", Toast.LENGTH_SHORT).show();
                }
                limpiar();
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Error: Ingresa números válidos en Stock", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiar() {
        editCodigo.setText("");
        editNombre.setText("");
        editCategoria.setText("");
        editPrecio.setText("");
        editStockActual.setText("");
        editStockMinimo.setText("5");
        editNombre.requestFocus();
    }
}
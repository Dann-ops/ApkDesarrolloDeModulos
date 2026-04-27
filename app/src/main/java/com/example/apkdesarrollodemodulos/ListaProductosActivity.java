package com.example.apkdesarrollodemodulos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;

public class ListaProductosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_productos);

        // 1. Configurar la Lista (ListView)
        ListView listView = findViewById(R.id.listViewProductos);
        ArrayList<Producto> lista = InventarioData.getInstance().getListaProductos();

        ProductoAdapter adapter = new ProductoAdapter(this, lista);
        listView.setAdapter(adapter);
        // -------------------

        // 2. Configurar el Botón de Registro
        Button btnAdd = findViewById(R.id.btnQuickAdd);
        if (btnAdd != null) {
            btnAdd.setOnClickListener(v -> {
                Intent intent = new Intent(ListaProductosActivity.this, MainActivity.class);
                startActivity(intent);
            });
        }

        // 3. Configurar Menú de abajo
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(R.id.nav_inventario);
            bottomNav.setOnItemSelectedListener(item -> {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    startActivity(new Intent(this, DashboardActivity.class));
                    finish();
                    return true;
                }
                return true;
            });
        }
    }
}

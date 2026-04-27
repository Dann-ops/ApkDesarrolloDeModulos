package com.example.apkdesarrollodemodulos;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;

public class AjustesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajustes);

        // 1. Para vincualar la vista al XML
        TabLayout tabLayout = findViewById(R.id.tabLayoutAjustes);
        LinearLayout layoutPermisos = findViewById(R.id.layoutPermisos);
        LinearLayout layoutVisuales = findViewById(R.id.layoutVisuales);
        ListView listUsuarios = findViewById(R.id.listUsuarios);
        TextView textEjemplo = findViewById(R.id.textEjemplo);
        RadioGroup groupSize = findViewById(R.id.groupSize);

        // 2. Configurar Lista de Personal (Pestaña Permisos)
        ArrayList<String> usuarios = new ArrayList<>();
        usuarios.add("Pablo - Administrador (ACTIVO)");
        usuarios.add("Dann Esteban - Desarrollador (ACTIVO)");
        usuarios.add("Auxiliar - Vendedor (ACTIVO)");
        usuarios.add("Invitado - Solo Lectura (INACTIVO)");

        ArrayAdapter<String> adapterU = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                usuarios
        );
        listUsuarios.setAdapter(adapterU);

        listUsuarios.setOnItemClickListener((parent, view, position, id) -> {
            String seleccionado = usuarios.get(position);
            Toast.makeText(this, "Gestionando permisos de: " + seleccionado, Toast.LENGTH_SHORT).show();
        });

        // 3. Lógica de Navegación entre Pestañas
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) { // Gestión de Permisos
                    layoutPermisos.setVisibility(View.VISIBLE);
                    layoutVisuales.setVisibility(View.GONE);
                } else { // Ajustes Visuales
                    layoutPermisos.setVisibility(View.GONE);
                    layoutVisuales.setVisibility(View.VISIBLE);
                }
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // 4. Lógica de Ajustes Visuales (Tamaño de fuente)
        groupSize.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbNormal) {
                textEjemplo.setTextSize(16);
                Toast.makeText(this, "Fuente: Normal", Toast.LENGTH_SHORT).show();
            } else if (checkedId == R.id.rbGrande) {
                textEjemplo.setTextSize(30);
                Toast.makeText(this, "Fuente: Grande aplicada", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
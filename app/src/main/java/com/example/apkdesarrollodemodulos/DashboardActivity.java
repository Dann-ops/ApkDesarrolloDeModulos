package com.example.apkdesarrollodemodulos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.*;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DashboardActivity extends AppCompatActivity {

    private BarChart barChart;
    private PieChart pieChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 1. Conectar los componentes de la interfaz (Views)
        barChart = findViewById(R.id.barChartStock);
        pieChart = findViewById(R.id.pieChartCategorias);
        ImageButton btnConfig = findViewById(R.id.btnConfiguracion);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        // 2. Lógica del Botón de Ajustes (La Tuerca)
        if (btnConfig != null) {
            btnConfig.setOnClickListener(v -> {
                // El Intent es el mensajero que abre la nueva pantalla
                Intent intent = new Intent(DashboardActivity.this, AjustesActivity.class);
                startActivity(intent);
            });
        }

        // 3. Lógica del Menú de Navegación Inferior
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(R.id.nav_home); // Marca "Inicio" como seleccionado
            bottomNav.setOnItemSelectedListener(item -> {
                int id = item.getItemId();
                if (id == R.id.nav_inventario) {
                    // Navega a la lista de productos
                    startActivity(new Intent(DashboardActivity.this, ListaProductosActivity.class));
                    return true;
                }
                return true;
            });
        }

        // 4. Carga inicial de datos
        cargarDatosGraficas();
        actualizarNumerosTarjetas();
    }

    // Método para calcular y mostrar el total de productos y stock bajo
    private void actualizarNumerosTarjetas() {
        ArrayList<Producto> lista = InventarioData.getInstance().getListaProductos();
        TextView txtTotal = findViewById(R.id.txtTotalHome);
        TextView txtBajo = findViewById(R.id.txtBajoStockHome);

        if (txtTotal != null) txtTotal.setText(String.valueOf(lista.size()));

        int bajo = 0;
        for (Producto p : lista) {
            if (p.getStockActual() <= p.getStockMinimo()) bajo++;
        }
        if (txtBajo != null) txtBajo.setText(String.valueOf(bajo));
    }

    // Método para generar las gráficas visuales
    private void cargarDatosGraficas() {
        ArrayList<Producto> lista = InventarioData.getInstance().getListaProductos();

        // Si no hay datos, Se limpia para evitar errores visuales
        if (lista.isEmpty()) {
            if (barChart != null) barChart.clear();
            if (pieChart != null) pieChart.clear();
            return;
        }

        // --- Gráfico de Barras (Stock por Producto) ---
        ArrayList<BarEntry> barEntries = new ArrayList<>();
        for (int i = 0; i < lista.size(); i++) {
            barEntries.add(new BarEntry(i, (float) lista.get(i).getStockActual()));
        }
        BarDataSet barDataSet = new BarDataSet(barEntries, "Stock Actual");
        barDataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        barChart.setData(new BarData(barDataSet));
        barChart.animateY(1000);
        barChart.getDescription().setEnabled(false);
        barChart.invalidate();

        // --- Gráfico de Dona (Productos por Categoría) ---
        HashMap<String, Integer> conteoCategorias = new HashMap<>();
        for (Producto p : lista) {
            String cat = p.getCategoria();
            conteoCategorias.put(cat, conteoCategorias.getOrDefault(cat, 0) + 1);
        }
        ArrayList<PieEntry> pieEntries = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : conteoCategorias.entrySet()) {
            pieEntries.add(new PieEntry(entry.getValue(), entry.getKey()));
        }
        PieDataSet pieDataSet = new PieDataSet(pieEntries, "");
        pieDataSet.setColors(ColorTemplate.PASTEL_COLORS);
        pieChart.setData(new PieData(pieDataSet));
        pieChart.animateXY(1000, 1000);
        pieChart.getDescription().setEnabled(false);
        pieChart.invalidate();
    }

    // Este método se ejecuta cada vez que se regresa a la pantalla
    @Override
    protected void onResume() {
        super.onResume();
        cargarDatosGraficas();
        actualizarNumerosTarjetas();
    }
}
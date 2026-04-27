package com.example.apkdesarrollodemodulos;

import java.util.ArrayList;

public class InventarioData {
    private static InventarioData instance;
    private ArrayList<Producto> listaProductos;

    private InventarioData() {
        listaProductos = new ArrayList<>();
    }

    public static synchronized InventarioData getInstance() {
        if (instance == null) {
            instance = new InventarioData();
        }
        return instance;
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }
}

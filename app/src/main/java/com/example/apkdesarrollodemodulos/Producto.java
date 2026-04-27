package com.example.apkdesarrollodemodulos;

public class Producto {
    private String nombre;
    private String categoria;
    private int stockActual;
    private int stockMinimo;

    // Constructor
    public Producto(String nombre, String categoria, int stockActual, int stockMinimo) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getNombre() { return nombre; }
    public int getStockActual() { return stockActual; }
    public int getStockMinimo() { return stockMinimo; }

    // Métodos Setter para poder editar los datos
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }
}

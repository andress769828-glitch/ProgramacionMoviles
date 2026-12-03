package com.example.listadecompras;

public class Item {

    private String nombre;
    private int cantidad;
    private int imagen;

    // Constructor
    public Item(String nombre, int cantidad, int imagen) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.imagen = imagen;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getImagen() {
        return imagen;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }
}

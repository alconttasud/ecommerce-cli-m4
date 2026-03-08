package com.ecommerce.model;

import java.util.HashMap;
import java.util.Map;

public class Carrito {

    private Map<Producto, Integer> items = new HashMap<>();

    public void agregarProducto(Producto producto, int cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida");
        }

        items.put(producto, items.getOrDefault(producto, 0) + cantidad);
    }

    public void quitarProducto(Producto producto) {
        items.remove(producto);
    }

    public double calcularTotalBase() {

        double total = 0;

        for (Map.Entry<Producto, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrecio() * entry.getValue();
        }

        return total;
    }

    public Map<Producto, Integer> getItems() {
        return items;
    }

    public void vaciar() {
        items.clear();
    }
}
package com.ecommerce.service;

import com.ecommerce.model.Producto;
import java.util.ArrayList;
import java.util.List;

public class Catalogo {

    private List<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public List<Producto> listarProductos() {
        return productos;
    }

    public Producto buscarPorId(int id) {

        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    public void eliminarProducto(int id) {
        productos.removeIf(p -> p.getId() == id);
    }
}
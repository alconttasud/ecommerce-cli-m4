package com.ecommerce.descuento;

import com.ecommerce.model.Carrito;
import com.ecommerce.model.Producto;

public class DescuentoPorCategoria implements Descuento {

    private String categoria;
    private double porcentaje;

    public DescuentoPorCategoria(String categoria, double porcentaje) {
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicar(Carrito carrito) {

        boolean contieneCategoria = carrito.getItems().keySet()
                .stream()
                .anyMatch(p -> p.getCategoria().equalsIgnoreCase(categoria));

        if (contieneCategoria) {
            return carrito.calcularTotalBase() * porcentaje;
        }

        return 0;
    }

    @Override
    public String getDescripcion() {
        return "Descuento " + (porcentaje * 100) + "% si compras categoría " + categoria;
    }
}
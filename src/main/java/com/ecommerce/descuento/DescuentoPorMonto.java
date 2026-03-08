package com.ecommerce.descuento;

import com.ecommerce.model.Carrito;

public class DescuentoPorMonto implements Descuento {

    private double minimo;
    private double porcentaje;

    public DescuentoPorMonto(double minimo, double porcentaje) {
        this.minimo = minimo;
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicar(Carrito carrito) {

        double total = carrito.calcularTotalBase();

        if (total >= minimo) {
            return total * porcentaje;
        }

        return 0;
    }

    @Override
    public String getDescripcion() {
        return "Descuento " + (porcentaje * 100) + "% si compras sobre $" + minimo;
    }
}
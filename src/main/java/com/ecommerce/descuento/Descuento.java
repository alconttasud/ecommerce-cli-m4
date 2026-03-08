package com.ecommerce.descuento;

import com.ecommerce.model.Carrito;

public interface Descuento {

    double aplicar(Carrito carrito);

    String getDescripcion();
}
import com.ecommerce.model.Carrito;
import com.ecommerce.model.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CarritoTest {

    @Test
    void testTotalCarrito() {

        Producto p = new Producto(1, "Laptop", "Tecnologia", 1000);

        Carrito carrito = new Carrito();
        carrito.agregarProducto(p, 2);

        assertEquals(2000, carrito.calcularTotalBase());
    }
}
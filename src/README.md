# Ecommerce CLI M4

Aplicación de consola en Java para la gestión de un catálogo de productos, carrito de compras y aplicación automática de descuentos.

Este proyecto fue desarrollado como práctica de **Programación Orientada a Objetos (POO)** utilizando Java.

---

# Funcionalidades

## Menú principal

1. ADMIN
2. USUARIO
3. SALIR

---

# ADMIN (Gestión de productos)

El administrador puede:

* Listar productos
* Buscar productos por nombre o categoría
* Crear producto
* Editar producto
* Eliminar producto (con confirmación)

Cada producto tiene:

* ID único
* Nombre
* Categoría
* Precio mayor a 0

---

# USUARIO (Carrito y compra)

El usuario puede:

* Listar productos
* Buscar productos
* Agregar productos al carrito
* Quitar productos del carrito
* Ver carrito
* Ver descuentos activos
* Confirmar compra

---

# Cálculos

Los cálculos del carrito funcionan de la siguiente forma:

subtotal = precio × cantidad

totalBase = suma de subtotales

totalFinal = totalBase − descuentosAplicados

---

# Descuentos automáticos

La aplicación evalúa automáticamente los descuentos al confirmar la compra.

### Descuento por monto

Si el total supera un monto mínimo se aplica un porcentaje de descuento.

Ejemplo:

Compra sobre $1000 → 10% descuento.

### Descuento por categoría

Si el carrito contiene productos de una categoría específica se aplica descuento.

Ejemplo:

Productos categoría Tecnología → 5% descuento.

---

# Validaciones

La aplicación incluye validaciones como:

* ID de producto existente
* Cantidad mayor a 0
* No se puede confirmar compra con carrito vacío

También se utiliza una excepción personalizada:

CantidadInvalidaException

---

# Tecnologías utilizadas

* Java
* Programación Orientada a Objetos
* Colecciones (List / Map)
* Comparator
* JUnit para pruebas

---

# Ejemplo de ejecución

MENU PRINCIPAL

1 ADMIN
2 USUARIO
0 SALIR

Seleccione una opción: 2

LISTA DE PRODUCTOS

1 Laptop Tecnología $1000
2 Mouse Tecnología $50

Agregar producto al carrito:
ID: 1
Cantidad: 2

TOTAL BASE: $2000

Descuentos aplicados:

10% por monto → -$200

TOTAL FINAL: $1800

Compra confirmada.

---

# Pruebas Unitarias

Se implementaron pruebas utilizando JUnit para:

* Cálculo de total del carrito
* Validación de cantidad
* Aplicación de descuentos

---

# Repositorio

Repositorio público en GitHub:

https://github.com/alconttasud/ecommerce-cli-m4

---

# Autor

Proyecto desarrollado por **Alexis Contreras Taiba**

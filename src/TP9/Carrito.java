
package tp9;

import java.util.ArrayList;
import java.util.List;

public class Carrito<T extends Producto<?>> {

    private List<T> productos;

    public Carrito() {
        productos = new ArrayList<>();
    }

    // Agrego un producto al carrito.
    public void agregarProducto(T producto) {
        productos.add(producto);
    }

    // Saco un producto del carrito.
    public void eliminarProducto(T producto) {
        productos.remove(producto);
    }

    // Y sumo los precios de todos los productos.
    public double calcularTotal() {
        double total = 0;

        for (T producto : productos) {
            total = total + producto.getPrecio();
        }

        return total;
    }
}
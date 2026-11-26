
package tp9;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Creo tres productos.
        Producto<Integer> p1 = new Producto<>(1, "Teclado", 25000);
        Producto<Integer> p2 = new Producto<>(2, "Mouse", 12000);
        Producto<Integer> p3 = new Producto<>(3, "Monitor", 150000);

        // Creo el carrito y agrego los productos.
        Carrito<Producto<Integer>> carrito = new Carrito<>();

        carrito.agregarProducto(p1);
        carrito.agregarProducto(p2);
        carrito.agregarProducto(p3);

        System.out.println("===== CARRITO =====");
        System.out.println("Total del carrito: $" + carrito.calcularTotal());

        // Saco el mouse y calculo el total otra vez.
        carrito.eliminarProducto(p2);

        System.out.println("Total despues de eliminar el mouse: $"
                + carrito.calcularTotal());

        // Creo una lista para guardar los pedidos.
        List<Pedido> pedidos = new ArrayList<>();

        pedidos.add(new Pedido(101, 45000,
                LocalDate.of(2026, 10, 5)));

        pedidos.add(new Pedido(102, 20000,
                LocalDate.of(2026, 10, 2)));

        pedidos.add(new Pedido(103, 70000,
                LocalDate.of(2026, 10, 8)));

        // Ordeno los pedidos por total.
        Collections.sort(pedidos);

        System.out.println("\n===== PEDIDOS ORDENADOS POR TOTAL =====");

        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
        }

        // Ahora ordeno los pedidos por fecha.
        Collections.sort(pedidos, new Comparador());

        System.out.println("\n===== PEDIDOS ORDENADOS POR FECHA =====");

        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
        }

        // Busco un pedido por su ID.
        Buscador<Pedido, Integer> buscador = new Buscador<>();

        Pedido encontrado = buscador.buscarPorId(pedidos, 102);

        System.out.println("\n===== BUSQUEDA DE PEDIDO =====");

        if (encontrado != null) {
            System.out.println("Pedido encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("No existe un pedido con ese ID.");
        }

        // Pruebo también con un ID que no existe.
        Pedido noEncontrado = buscador.buscarPorId(pedidos, 999);

        if (noEncontrado != null) {
            System.out.println(noEncontrado);
        } else {
            System.out.println("No existe un pedido con ID 999.");
        }
    }
}
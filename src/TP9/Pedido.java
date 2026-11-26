
package tp9;

import java.time.LocalDate;

public class Pedido implements Identificable<Integer>,
        Comparable<Pedido> {

    private Integer id;
    private double total;
    private LocalDate fecha;

    public Pedido(Integer id, double total, LocalDate fecha) {
        this.id = id;
        this.total = total;
        this.fecha = fecha;
    }

    @Override
    public Integer getId() {
        return id;
    }

    public double getTotal() {
        return total;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    // Comparo los pedidos según su total.
    @Override
    public int compareTo(Pedido otroPedido) {
        return Double.compare(this.total, otroPedido.total);
    }

    @Override
    public String toString() {
        return "Pedido ID: " + id
                + " - Total: $" + total
                + " - Fecha: " + fecha;
    }
}
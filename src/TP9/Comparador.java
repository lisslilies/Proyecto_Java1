
package tp9;

import java.util.Comparator;

public class Comparador implements Comparator<Pedido> {

    // Ordeno los pedidos por fecha, del más antiguo al más nuevo.
    @Override
    public int compare(Pedido pedido1, Pedido pedido2) {
        return pedido1.getFecha().compareTo(pedido2.getFecha());
    }
}
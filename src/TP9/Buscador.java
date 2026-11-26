
package tp9;

import java.util.List;

public class Buscador<T extends Identificable<K>, K> {

    // Busco un elemento comparando su ID.
    public <E extends T> E buscarPorId(
            List<? extends E> lista, K idBuscado) {

        for (E elemento : lista) {
            if (elemento.getId().equals(idBuscado)) {
                return elemento;
            }
        }

        // Si no encuentro el ID, devuelvo null.
        return null;
    }
}
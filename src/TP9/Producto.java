package tp9;

public class Producto<T> {

    private T id;
    private String nombre;
    private double precio;

    // Guardo los datos del producto.
    public Producto(T id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public T getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " - Nombre: " + nombre
                + " - Precio: $" + precio;
    }
}
package inventario;

// Clase abstracta base para todos los productos
public abstract class Producto {

    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int stock;

    // Constructor
    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Método abstracto (obliga a las subclases a implementarlo)
    public abstract void mostrarInfo();

    // Método común
    public double calcularValorInventario() {
        return precio * stock;
    }
}
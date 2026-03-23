package inventario;

// Clase hija que hereda de Producto e implementa Descontable
public class Electronico extends Producto implements Descontable {

    private int garantiaMeses;

    // Constructor
    public Electronico(String codigo, String nombre, double precio, int stock, int garantiaMeses) {
        super(codigo, nombre, precio, stock);
        this.garantiaMeses = garantiaMeses;
    }

    // Implementación del método abstracto
    @Override
    public void mostrarInfo() {
        System.out.println("=== Producto Electrónico ===");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Valor total: $" + calcularValorInventario());
    }

    // Implementación de la interfaz
    @Override
    public double aplicarDescuento(double porcentaje) {
        return precio - (precio * porcentaje / 100);
    }
}
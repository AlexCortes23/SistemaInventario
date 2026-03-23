package inventario;

public class Alimento extends Producto implements Descontable {

    private String fechaCaducidad;

    public Alimento(String codigo, String nombre, double precio, int stock, String fechaCaducidad) {
        super(codigo, nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Producto Alimento ===");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Caducidad: " + fechaCaducidad);
        System.out.println("Valor total: $" + calcularValorInventario());
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        return precio - (precio * porcentaje / 100);
    }
}
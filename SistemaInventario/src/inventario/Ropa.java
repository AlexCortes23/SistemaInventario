package inventario;

public class Ropa extends Producto implements Descontable {

    private String talla;
    private String material;

    public Ropa(String codigo, String nombre, double precio, int stock, String talla, String material) {
        super(codigo, nombre, precio, stock);
        this.talla = talla;
        this.material = material;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Producto Ropa ===");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Talla: " + talla);
        System.out.println("Material: " + material);
        System.out.println("Valor total: $" + calcularValorInventario());
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        return precio - (precio * porcentaje / 100);
    }
}
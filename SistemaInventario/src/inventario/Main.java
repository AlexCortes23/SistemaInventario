package inventario;

public class Main {
    public static void main(String[] args) {

        Producto[] inventario = new Producto[3];

        inventario[0] = new Electronico("E001", "Laptop", 15000, 5, 24);
        inventario[1] = new Alimento("A001", "Leche", 30, 20, "10/04/2026");
        inventario[2] = new Ropa("R001", "Playera", 250, 10, "M", "Algodón");

        for (Producto p : inventario) {
            p.mostrarInfo();
            System.out.println("Precio con descuento: $" + ((Descontable)p).aplicarDescuento(10));
            System.out.println("----------------------------");
        }
    }
}
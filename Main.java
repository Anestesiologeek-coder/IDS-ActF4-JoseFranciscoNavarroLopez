import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Producto> inventario = new ArrayList<>();

        inventario.add(new Electronico("E001", "Laptop", 14500.00, 3, "Lenovo", 12));
        inventario.add(new Alimento("A001", "Leche", 28.50, 20, "2026-09-15", true));
        inventario.add(new Ropa("R001", "Playera", 199.90, 15, "M", "Algodón"));

        for (Producto producto : inventario) {
            producto.mostrarInformacion();
            System.out.println("-------------------------");
        }
    }
}



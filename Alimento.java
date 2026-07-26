public class Alimento extends Producto {
    private String fechaCaducidad;
    private boolean perecedero;

    public Alimento(String codigo, String nombre, double precio, int cantidad,
                    String fechaCaducidad, boolean perecedero) {
        super(codigo, nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
        this.perecedero = perecedero;
    }

    @Override
    public String obtenerCategoria() { return "Alimento"; }
}


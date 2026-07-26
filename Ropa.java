public class Ropa extends Producto {
    private String talla;
    private String material;

    public Ropa(String codigo, String nombre, double precio, int cantidad,
                String talla, String material) {
        super(codigo, nombre, precio, cantidad);
        this.talla = talla;
        this.material = material;
    }

    @Override
    public String obtenerCategoria() { return "Ropa"; }
}


public class Electronico extends Producto {
    private String marca;
    private int garantiaMeses;

    public Electronico(String codigo, String nombre, double precio, int cantidad,
                       String marca, int garantiaMeses) {
        super(codigo, nombre, precio, cantidad);
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public String obtenerCategoria() { return "Electrónico"; }
}


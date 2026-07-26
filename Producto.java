public abstract class Producto implements Inventariable {
    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidad;

    public Producto(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public abstract String obtenerCategoria();

    @Override
    public double calcularValorTotal() {
        return precio * cantidad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Categoría: " + obtenerCategoria());
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Valor total: $" + calcularValorTotal());
    }
}


import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<>();

    // Método para agregar un producto a la tienda
    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
    }

    // Método para mostrar todos los productos en la tienda
    public void mostrarProductos() {
        System.out.println("--- Inventario de la Tienda Electrónica ---");
        if (listaDeProductos.isEmpty()) {
            System.out.println("No hay productos disponibles en la tienda.");
            return;
        }
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
            System.out.println("-----------------------");
        }
    }

    // Buscar un producto por nombre
    public ProductoElectrodomestico buscarProductoPorNombre(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null; // Retorna null si no se encuentra el producto
    }

    // Método para reducir la cantidad disponible de un producto
    public void venderProducto(String nombre, int cantidad) {
        ProductoElectrodomestico producto = buscarProductoPorNombre(nombre);
        if (producto != null) {
            int cantidadDisponible = producto.getCantidadDisponible();
            if (cantidadDisponible >= cantidad) {
                producto.setCantidadDisponible(cantidadDisponible - cantidad);
                System.out.println("Venta realizada: " + cantidad + " unidades de " + nombre);
            } else {
                System.out.println("No hay suficiente stock para " + nombre);
            }
        } else {
            System.out.println("Producto no encontrado: " + nombre);
        }
    }
}

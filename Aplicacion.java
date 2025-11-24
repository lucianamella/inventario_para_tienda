public class Aplicacion {

    // Instancias de TiendaElectronica
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();
        ComputadoraPortatil computador1 = new ComputadoraPortatil("Computador Gamer", 850.000, 8, "Intel i5", 16, 512);
        ComputadoraPortatil tablet1 = new ComputadoraPortatil("Tablet XIAOMI", 199.999, 5, "Snapdragon 662", 4, 128);
        ProductoElectrodomestico refrigerador1 = new ProductoElectrodomestico("Refrigerador Samsung", 499.999, 0);
        ProductoElectrodomestico refrigerador2 = new ProductoElectrodomestico("Refrigerador LG", 489.999, 5);
        Televisor televisor1 = new Televisor("Televisor Samsung", 985.000, 3, 55, true);
        Televisor televisor2 = new Televisor("Televisor SONY", 180.990, 1, 65, false);

        // Agregar productos a la tienda
        tienda.agregarProducto(computador1);
        tienda.agregarProducto(tablet1);
        tienda.agregarProducto(refrigerador1);
        tienda.agregarProducto(refrigerador2);
        tienda.agregarProducto(televisor1);
        tienda.agregarProducto(televisor2);

        // Mostrar productos de la tienda
        tienda.mostrarProductos();

        // Venta de productos
        tienda.venderProducto("Computador Gamer", 2);
        tienda.mostrarProductos();
        tienda.venderProducto("Tablet XIAOMI", 1);
        tienda.mostrarProductos();
        tienda.venderProducto("Refrigerador Samsung", 1);
        tienda.mostrarProductos();
        tienda.venderProducto("Refrigerador LG", 6);
        tienda.mostrarProductos();
        tienda.venderProducto("Televisor Samsung", 4);
        tienda.mostrarProductos();
        tienda.venderProducto("Televisor SONY", 1);
        tienda.mostrarProductos();

    }

}

 
public class ProductoElectrodomestico {
    private String nombre; 
    private double precio; 
    private int cantidadDisponible; 

    // Constructor 1: inicializa los 3 atributos
    public ProductoElectrodomestico(String nombre, double precio, int cantidadDisponible) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    // Constructor 2: sobrecargado. Solo nombre y precio
    // cantidadDisponible queda por defecto en 0
    public ProductoElectrodomestico(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = 0;  // valor por defecto
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    // Método para imprimir la información del producto
    public void mostrarInformacion() {
        System.out.println("Nombre del producto: " + nombre);
        System.out.println("Precio del producto: $" + this.getPrecio());
        System.out.println("Hay una cantidad de: " + this.getCantidadDisponible() + " unidades disponibles");
    }

    
}
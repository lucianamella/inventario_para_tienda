

public class Televisor extends ProductoElectrodomestico {
    private int pulgadas;
    private boolean esSmartTV;

    // Constructor 1: inicializa todos los atributos, incluyendo los heredados
    public Televisor(String nombre, double precio, int cantidadDisponible, int pulgadas, boolean esSmartTV) {
        super(nombre, precio, cantidadDisponible);
        this.pulgadas = pulgadas;
        this.esSmartTV = esSmartTV;
    }

    // Constructor 2: sobrecargado. Solo nombre y precio para el producto base
    // cantidadDisponible queda por defecto en 0
    public Televisor(String nombre, double precio, int pulgadas, boolean esSmartTV) {
        super(nombre, precio);
        this.pulgadas = pulgadas;
        this.esSmartTV = esSmartTV;
    }

    // Getters y Setters
    public int getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(int pulgadas) {
        this.pulgadas = pulgadas;
    }

    public boolean isEsSmartTV() {
        return esSmartTV;
    }

    public void setEsSmartTV(boolean esSmartTV) {
        this.esSmartTV = esSmartTV;
    }

    // Método para imprimir la información del televisor
    public void mostrarInformacion() {
        System.out.println("---Televisor---");
        super.mostrarInformacion();
        System.out.println("Tamaño en pulgadas: " + pulgadas + "''");
        System.out.println("¿Es Smart TV?: " + (esSmartTV ? "Sí" : "No"));
    }
    
}

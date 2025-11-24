public class ComputadoraPortatil extends ProductoElectrodomestico {
    private String procesador;
    private int ram; // en GB
    private int almacenamiento; // en GB

    // Constructor 1: inicializa todos los atributos
    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String procesador, int ram, int almacenamiento) {
        super(nombre, precio, cantidadDisponible);
        this.procesador = procesador;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
    }

    // Constructor 2: sobrecargado.
    public ComputadoraPortatil(String nombre, double precio, String procesador, int ram, int almacenamiento) {
        super(nombre, precio);
        this.procesador = procesador;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
    }

    // Getters y Setters
    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(int almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    // Método para imprimir la información de la computadora portátil
    public void mostrarInformacion() {
        System.out.println("---Computadora Portátil---");
        super.mostrarInformacion(); 
        System.out.println("Procesador: " + procesador);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Almacenamiento: " + almacenamiento + " GB");
    }
    
}

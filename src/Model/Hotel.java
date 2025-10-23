package Model;


/**
 * Clase que representa un Hotel en el sistema StayNow
 * @author juan acevedo
 */
public class Hotel extends Alojamiento {
    private int estrellas;
    private boolean servicioDesayuno;
    
    /**
     * Constructor de la clase Hotel
     * @param codigo Código único del hotel
     * @param nombre Nombre del hotel
     * @param ubicacion Ubicación del hotel
     * @param precioPorNoche Precio por noche
     * @param estrellas Número de estrellas (1-5)
     * @param servicioDesayuno Indica si incluye desayuno
     */
    public Hotel(String codigo, String nombre, String ubicacion, double precioPorNoche, 
                 int estrellas, boolean servicioDesayuno) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.estrellas = estrellas;
        this.servicioDesayuno = servicioDesayuno;
    }
    
    /**
     * Calcula el costo de estadía con recargos por estrellas y desayuno
     * @param dias Número de días de estadía
     * @return Costo total con recargos aplicados
     */
    @Override
    public double calcularCostoEstadia(int dias) {
        double costoBase = precioPorNoche * dias;
        
        // Recargo por estrellas (5% por cada estrella sobre 3)
        if (estrellas > 3) {
            double recargoEstrellas = (estrellas - 3) * 0.05;
            costoBase += costoBase * recargoEstrellas;
        }
        
        // Recargo por servicio de desayuno
        if (servicioDesayuno) {
            costoBase += 15.0 * dias; // $15 adicionales por día por desayuno
        }
        
        return costoBase;
    }
    
    /**
     * Muestra información detallada del hotel
     */
    @Override
    public void mostrarInfo() {
        System.out.println("=== INFORMACIÓN DEL HOTEL ===");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Ubicación: " + ubicacion);
        System.out.println("Precio por noche: $" + precioPorNoche);
        System.out.println("Estrellas: " + estrellas);
        System.out.println("Servicio de desayuno: " + (servicioDesayuno ? "Sí" : "No"));
        System.out.println("Tipo: Hotel");
    }
    
    /**
     * Convierte el hotel a formato CSV
     * @return String en formato CSV
     */
    @Override
    public String toCSV() {
        return String.format("HOTEL,%s,%s,%s,%.2f,%d,%b", 
            codigo, nombre, ubicacion, precioPorNoche, estrellas, servicioDesayuno);
    }
    
    // Getters específicos
    public int getEstrellas() { return estrellas; }
    public boolean isServicioDesayuno() { return servicioDesayuno; }
    
    /**
     * Representación específica del hotel
     * @return String con información del hotel
     */
    @Override
    public String toString() {
        return String.format("Hotel[%s - %s, %s, %d estrellas, Desayuno: %s, $%.2f/noche]", 
            codigo, nombre, ubicacion, estrellas, 
            servicioDesayuno ? "Sí" : "No", precioPorNoche);
    }
}


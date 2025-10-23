package Model;

/**
 * Clase que representa una Cabaña en el sistema StayNow
 * @author juan acevedo
 */
public class Cabaña extends Alojamiento {
    private String zona;
    private int capacidadPersonas;
    
    /**
     * Constructor de la clase Cabaña
     * @param codigo Código único de la cabaña
     * @param nombre Nombre de la cabaña
     * @param ubicacion Ubicación de la cabaña
     * @param precioPorNoche Precio por noche
     * @param zona Zona donde se encuentra la cabaña
     * @param capacidadPersonas Capacidad máxima de personas
     */
    public Cabaña(String codigo, String nombre, String ubicacion, double precioPorNoche, 
                  String zona, int capacidadPersonas) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.zona = zona;
        this.capacidadPersonas = capacidadPersonas;
    }
    
    /**
     * Calcula el costo de estadía con recargos por zona premium
     * @param dias Número de días de estadía
     * @return Costo total con recargos aplicados
     */
    @Override
    public double calcularCostoEstadia(int dias) {
        double costoBase = precioPorNoche * dias;
        
        // Recargo por zonas premium
        if (zona.equalsIgnoreCase("playa") || zona.equalsIgnoreCase("montaña")) {
            costoBase *= 1.15; // 15% de recargo por zonas premium
        }
        
        // Recargo por capacidad (para grupos grandes)
        if (capacidadPersonas > 4) {
            costoBase *= 1.10; // 10% de recargo para cabañas de más de 4 personas
        }
        
        return costoBase;
    }
    
    /**
     * Muestra información detallada de la cabaña
     */
    @Override
    public void mostrarInfo() {
        System.out.println("=== INFORMACIÓN DE LA CABAÑA ===");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Ubicación: " + ubicacion);
        System.out.println("Precio por noche: $" + precioPorNoche);
        System.out.println("Zona: " + zona);
        System.out.println("Capacidad: " + capacidadPersonas + " personas");
        System.out.println("Tipo: Cabaña");
    }
    
    /**
     * Convierte la cabaña a formato CSV
     * @return String en formato CSV
     */
    @Override
    public String toCSV() {
        return String.format("CABAÑA,%s,%s,%s,%.2f,%s,%d", 
            codigo, nombre, ubicacion, precioPorNoche, zona, capacidadPersonas);
    }
    
    // Getters específicos
    public String getZona() { return zona; }
    public int getCapacidadPersonas() { return capacidadPersonas; }
    
    /**
     * Representación específica de la cabaña
     * @return String con información de la cabaña
     */
    @Override
    public String toString() {
        return String.format("Cabaña[%s - %s, %s, Zona: %s, Capacidad: %d personas, $%.2f/noche]", 
            codigo, nombre, ubicacion, zona, capacidadPersonas, precioPorNoche);
    }
}
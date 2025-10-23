package Model;

/**
 * Clase que representa un Apartamento en el sistema StayNow
 * @author juan acevedo
 */
public class Apartamento extends Alojamiento {
    private int numHabitaciones;
    private boolean tieneParqueadero;
    
    /**
     * Constructor de la clase Apartamento
     * @param codigo Código único del apartamento
     * @param nombre Nombre del apartamento
     * @param ubicacion Ubicación del apartamento
     * @param precioPorNoche Precio por noche
     * @param numHabitaciones Número de habitaciones
     * @param tieneParqueadero Indica si tiene parqueadero
     */
    public Apartamento(String codigo, String nombre, String ubicacion, double precioPorNoche, 
                       int numHabitaciones, boolean tieneParqueadero) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.numHabitaciones = numHabitaciones;
        this.tieneParqueadero = tieneParqueadero;
    }
    
    /**
     * Calcula el costo de estadía con descuentos por larga estadía
     * @param dias Número de días de estadía
     * @return Costo total con descuentos aplicados
     */
    @Override
    public double calcularCostoEstadia(int dias) {
        double costoBase = precioPorNoche * dias;
        
        // Descuento por estadías largas en apartamentos
        if (dias >= 7) {
            costoBase *= 0.90; // 10% de descuento para estadías de 7+ días
        } else if (dias >= 3) {
            costoBase *= 0.95; // 5% de descuento para estadías de 3-6 días
        }
        
        // Recargo por parqueadero
        if (tieneParqueadero) {
            costoBase += 10.0 * dias; // $10 adicionales por día por parqueadero
        }
        
        return costoBase;
    }
    
    /**
     * Muestra información detallada del apartamento
     */
    @Override
    public void mostrarInfo() {
        System.out.println("=== INFORMACIÓN DEL APARTAMENTO ===");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Ubicación: " + ubicacion);
        System.out.println("Precio por noche: $" + precioPorNoche);
        System.out.println("Número de habitaciones: " + numHabitaciones);
        System.out.println("Parqueadero: " + (tieneParqueadero ? "Sí" : "No"));
        System.out.println("Tipo: Apartamento");
    }
    
    /**
     * Convierte el apartamento a formato CSV
     * @return String en formato CSV
     */
    @Override
    public String toCSV() {
        return String.format("APARTAMENTO,%s,%s,%s,%.2f,%d,%b", 
            codigo, nombre, ubicacion, precioPorNoche, numHabitaciones, tieneParqueadero);
    }
    
    // Getters específicos
    public int getNumHabitaciones() { return numHabitaciones; }
    public boolean isTieneParqueadero() { return tieneParqueadero; }
    
    /**
     * Representación específica del apartamento
     * @return String con información del apartamento
     */
    @Override
    public String toString() {
        return String.format("Apartamento[%s - %s, %s, %d hab, Parqueadero: %s, $%.2f/noche]", 
            codigo, nombre, ubicacion, numHabitaciones, 
            tieneParqueadero ? "Sí" : "No", precioPorNoche);
    }
}


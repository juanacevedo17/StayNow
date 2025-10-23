package Model;

import java.io.Serializable;


/**
 * Clase abstracta que representa un alojamiento en el sistema StayNow
 * @author juan acevedo
 */
public abstract class Alojamiento implements Serializable {
    protected String codigo;
    protected String nombre;
    protected String ubicacion;
    protected double precioPorNoche;
    
    /**
     * Constructor de la clase Alojamiento
     * @param codigo Código único del alojamiento
     * @param nombre Nombre del alojamiento
     * @param ubicacion Ubicación del alojamiento
     * @param precioPorNoche Precio por noche del alojamiento
     */
    public Alojamiento(String codigo, String nombre, String ubicacion, double precioPorNoche) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.precioPorNoche = precioPorNoche;
    }
    
    /**
     * Calcula el costo de la estadía según los días
     * @param dias Número de días de estadía
     * @return Costo total de la estadía
     */
    public abstract double calcularCostoEstadia(int dias);
    
    /**
     * Muestra la información del alojamiento
     */
    public abstract void mostrarInfo();
    
    /**
     * Convierte el alojamiento a formato CSV
     * @return String en formato CSV
     */
    public abstract String toCSV();
    
    // Getters y Setters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public double getPrecioPorNoche() { return precioPorNoche; }
    
    /**
     * Representación en string del alojamiento
     * @return String con información básica
     */
    @Override
    public String toString() {
        return String.format("%s - %s (%s) - $%.2f por noche", 
            codigo, nombre, ubicacion, precioPorNoche);
    }
}
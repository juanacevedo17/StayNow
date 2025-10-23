package Model;
import java.io.Serializable;

/**
 * Clase que representa un cliente en el sistema StayNow
 * @author juan acevedo
 */
public class Cliente implements Serializable {
    private String id;
    private String nombre;
    private String email;
    
    /**
     * Constructor de la clase Cliente
     * @param id Identificador único del cliente
     * @param nombre Nombre completo del cliente
     * @param email Email del cliente
     */
    public Cliente(String id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }
    
    /**
     * Muestra la información del cliente
     */
    public void mostrarInfo() {
        System.out.println("=== INFORMACIÓN DEL CLIENTE ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Email: " + email);
    }
    
    /**
     * Convierte el cliente a formato CSV
     * @return String en formato CSV
     */
    public String toCSV() {
        return String.format("%s,%s,%s", id, nombre, email);
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    /**
     * Representación en string del cliente
     * @return String con información del cliente
     */
    @Override
    public String toString() {
        return String.format("Cliente[ID: %s, Nombre: %s, Email: %s]", id, nombre, email);
    }
}
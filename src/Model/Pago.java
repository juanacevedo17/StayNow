package Model;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase que representa un pago en el sistema StayNow
 * Tiene relación de asociación con Reserva
 * @author juan acevedo
 */
public class Pago implements Serializable {
    private String idPago;
    private Reserva reserva;
    private double monto;
    private String metodoPago;
    private LocalDateTime fechaPago;
    
    /**
     * Constructor de la clase Pago
     * @param reserva Reserva asociada al pago
     * @param metodoPago Método de pago utilizado
     */
    public Pago(Reserva reserva, String metodoPago) {
        this.idPago = "PAGO-" + System.currentTimeMillis();
        this.reserva = reserva;
        this.monto = reserva.getTotalReserva();
        this.metodoPago = metodoPago;
        this.fechaPago = LocalDateTime.now();
        
        // Cambiar estado de la reserva a CONFIRMADA
        reserva.setEstado("CONFIRMADA");
    }
    
    /**
     * Registra el pago y actualiza el estado
     * @return true si el pago se registró correctamente
     */
    public boolean registrarPago() {
        // En una implementación real, aquí se conectaría con un gateway de pago
        System.out.println("Procesando pago...");
        System.out.println("Pago registrado exitosamente!");
        return true;
    }
    
    /**
     * Convierte el pago a formato CSV
     * @return String en formato CSV
     */
    public String toCSV() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("%s,%s,%.2f,%s,%s", 
            idPago, reserva.getIdReserva(), monto, metodoPago, fechaPago.format(formatter));
    }
    
    // Getters
    public String getIdPago() { return idPago; }
    public Reserva getReserva() { return reserva; }
    public double getMonto() { return monto; }
    public String getMetodoPago() { return metodoPago; }
    public LocalDateTime getFechaPago() { return fechaPago; }
    
    /**
     * Representación en string del pago
     * @return String con información del pago
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("Pago[ID: %s, Reserva: %s, Monto: $%.2f, Método: %s, Fecha: %s]", 
            idPago, reserva.getIdReserva(), monto, metodoPago, fechaPago.format(formatter));
    }
}
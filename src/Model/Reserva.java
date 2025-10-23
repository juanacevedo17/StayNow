package Model;
import Excepciones.FechaInvalidaException;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Clase que representa una reserva en el sistema StayNow
 * Utiliza composición con Cliente y Alojamiento
 * @author juan acevedo
 */
public class Reserva implements Serializable {
    private String idReserva;
    private Cliente cliente;
    private Alojamiento alojamiento;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private double totalReserva;
    private String estado;
    
    /**
     * Constructor de la clase Reserva
     * @param cliente Cliente que realiza la reserva
     * @param alojamiento Alojamiento reservado
     * @param fechaEntrada Fecha de entrada
     * @param fechaSalida Fecha de salida
     * @throws FechaInvalidaException Si las fechas son inválidas
     */
    public Reserva(Cliente cliente, Alojamiento alojamiento, 
                   LocalDate fechaEntrada, LocalDate fechaSalida) throws FechaInvalidaException {
        this.idReserva = "RES-" + System.currentTimeMillis();
        this.cliente = cliente;
        this.alojamiento = alojamiento;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.estado = "PENDIENTE";
        
        validarFechas();
        calcularTotal();
    }
    
    /**
     * Valida que las fechas de la reserva sean correctas
     * @throws FechaInvalidaException Si las fechas son inválidas
     */
    private void validarFechas() throws FechaInvalidaException {
        if (fechaEntrada.isBefore(LocalDate.now())) {
            throw new FechaInvalidaException("La fecha de entrada no puede ser en el pasado");
        }
        
        if (fechaSalida.isBefore(fechaEntrada) || fechaSalida.isEqual(fechaEntrada)) {
            throw new FechaInvalidaException("La fecha de salida debe ser posterior a la fecha de entrada");
        }
    }
    
    /**
     * Calcula el número de días de la estadía
     * @return Número de días entre entrada y salida
     */
    public int calcularDias() {
        return (int) ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
    }
    
    /**
     * Calcula el total de la reserva usando polimorfismo
     */
    public void calcularTotal() {
        int dias = calcularDias();
        this.totalReserva = alojamiento.calcularCostoEstadia(dias);
    }
    
    /**
     * Convierte la reserva a formato CSV
     * @return String en formato CSV
     */
    public String toCSV() {
        return String.format("%s,%s,%s,%s,%s,%.2f,%s", 
            idReserva, cliente.getId(), alojamiento.getCodigo(), 
            fechaEntrada.toString(), fechaSalida.toString(), 
            totalReserva, estado);
    }
    
    // Getters y Setters
    public String getIdReserva() { return idReserva; }
    public Cliente getCliente() { return cliente; }
    public Alojamiento getAlojamiento() { return alojamiento; }
    public LocalDate getFechaEntrada() { return fechaEntrada; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public double getTotalReserva() { return totalReserva; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    /**
     * Representación en string de la reserva
     * @return String con información de la reserva
     */
    @Override
    public String toString() {
        return String.format("Reserva[ID: %s, Cliente: %s, Alojamiento: %s, %s a %s, %d días, Total: $%.2f, Estado: %s]", 
            idReserva, cliente.getNombre(), alojamiento.getNombre(), 
            fechaEntrada, fechaSalida, calcularDias(), totalReserva, estado);
    }
}
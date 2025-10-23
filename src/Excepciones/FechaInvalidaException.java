package Excepciones;
/**
 * Excepción personalizada para fechas inválidas en reservas
 * @author juan acevedo
 */
public class FechaInvalidaException extends Exception {
    public FechaInvalidaException(String mensaje) {
        super(mensaje);
    }
    
    public FechaInvalidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

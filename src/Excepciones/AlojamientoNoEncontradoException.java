package Excepciones;
/**
 * Excepción personalizada para alojamientos no encontrados
 * @author juan acevedo
 */
public class AlojamientoNoEncontradoException extends Exception {
    public AlojamientoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
    
    public AlojamientoNoEncontradoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
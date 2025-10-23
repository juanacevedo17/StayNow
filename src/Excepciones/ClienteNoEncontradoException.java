package Excepciones;
/**
 * Excepción personalizada cuando no se encuentra un cliente
 * @author juan acevedo
 */
public class ClienteNoEncontradoException extends Exception {
    public ClienteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
    
    public ClienteNoEncontradoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}


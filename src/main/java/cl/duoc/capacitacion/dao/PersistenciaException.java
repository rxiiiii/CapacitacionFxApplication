package cl.duoc.capacitacion.dao;

public class PersistenciaException extends RuntimeException {
    public PersistenciaException(String message,Throwable cause) {
        super(message,cause);
    }
}

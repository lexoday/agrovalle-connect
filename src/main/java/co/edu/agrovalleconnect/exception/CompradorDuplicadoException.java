package co.edu.agrovalleconnect.exception;

/** Conflicto de correo o NIT durante el registro de comprador. */
public class CompradorDuplicadoException extends RuntimeException {
  public CompradorDuplicadoException(final String message) {
    super(message);
  }
}

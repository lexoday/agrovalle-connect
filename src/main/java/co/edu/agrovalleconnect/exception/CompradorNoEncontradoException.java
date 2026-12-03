package co.edu.agrovalleconnect.exception;

/** Comprador inexistente. */
public class CompradorNoEncontradoException extends RuntimeException {
  public CompradorNoEncontradoException(final Long id) {
    super("No existe comprador con id " + id);
  }
}

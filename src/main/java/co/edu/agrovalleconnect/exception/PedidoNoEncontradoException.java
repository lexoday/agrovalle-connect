package co.edu.agrovalleconnect.exception;

/** Pedido inexistente. */
public class PedidoNoEncontradoException extends RuntimeException {
  public PedidoNoEncontradoException(final Long id) {
    super("No existe pedido con id " + id);
  }
}

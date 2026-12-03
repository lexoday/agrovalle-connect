package co.edu.agrovalleconnect.exception;

/** La cosecha no tiene cantidad suficiente para confirmar el pedido. */
public class StockInsuficienteException extends RuntimeException {
  public StockInsuficienteException(final Long productoId) {
    super("Stock insuficiente para el producto " + productoId);
  }
}

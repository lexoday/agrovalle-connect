package co.edu.agrovalleconnect.event;

/** Evento publicado tras reservar de forma transaccional el inventario de un pedido. */
public record PedidoConfirmadoEvent(Long pedidoId, String compradorCorreo) {}

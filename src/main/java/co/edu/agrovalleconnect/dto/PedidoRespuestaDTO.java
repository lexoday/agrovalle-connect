package co.edu.agrovalleconnect.dto;

import co.edu.agrovalleconnect.model.Pedido;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Vista pública de un pedido y el total calculado en servidor. */
public record PedidoRespuestaDTO(
    Long id,
    String estado,
    String compradorCorreo,
    LocalDateTime fechaCreacion,
    BigDecimal total,
    List<Item> items) {

  /** Conserva compatibilidad con los consumidores que aún no envían la fecha. */
  public PedidoRespuestaDTO(
      final Long id,
      final String estado,
      final String compradorCorreo,
      final BigDecimal total,
      final List<Item> items) {
    this(id, estado, compradorCorreo, null, total, items);
  }

  /** Línea resumida del pedido. */
  public record Item(
      Long productoId, String producto, BigDecimal cantidadKg, BigDecimal precioUnitario) {}

  /** Convierte la entidad y calcula el total a partir del precio capturado. */
  public static PedidoRespuestaDTO desde(final Pedido pedido) {
    List<Item> items =
        pedido.getDetalles().stream()
            .map(
                d ->
                    new Item(
                        d.getProducto().getId(),
                        d.getProducto().getNombre(),
                        d.getCantidadKg(),
                        d.getPrecioUnitario()))
            .toList();
    BigDecimal total = items.stream()
        .map(i -> i.cantidadKg().multiply(i.precioUnitario()))
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    return new PedidoRespuestaDTO(
        pedido.getId(),
        pedido.getEstado().name(),
        pedido.getComprador().getCorreo(),
        pedido.getFechaCreacion(),
        total,
        items);
  }
}

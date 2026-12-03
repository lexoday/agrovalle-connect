package co.edu.agrovalleconnect.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Component;
import co.edu.agrovalleconnect.model.NotificacionPedido;
import co.edu.agrovalleconnect.repository.NotificacionPedidoRepository;

/** Observa confirmaciones y registra la notificación para el canal de despacho. */
@Component
public class NotificacionPedidoObserver {

  private static final Logger LOGGER = LoggerFactory.getLogger(NotificacionPedidoObserver.class);
  private final NotificacionPedidoRepository repository;

  public NotificacionPedidoObserver(final NotificacionPedidoRepository repository) {
    this.repository = repository;
  }

  /** Recibe el evento sin acoplar la lógica de inventario al canal de notificación. */
  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void alConfirmar(final PedidoConfirmadoEvent evento) {
    NotificacionPedido notificacion = new NotificacionPedido();
    notificacion.setPedidoId(evento.pedidoId());
    notificacion.setDestinatarioCorreo(evento.compradorCorreo());
    notificacion.setMensaje("El pedido " + evento.pedidoId() + " fue confirmado y el stock reservado.");
    try {
      repository.save(notificacion);
    } catch (RuntimeException exception) {
      LOGGER.error("No se pudo almacenar la notificación del pedido {}", evento.pedidoId(), exception);
      return;
    }
    LOGGER.info(
        "Pedido {} confirmado; notificar al comprador {}",
        evento.pedidoId(),
        evento.compradorCorreo());
  }
}

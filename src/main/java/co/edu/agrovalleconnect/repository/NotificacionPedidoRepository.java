package co.edu.agrovalleconnect.repository;

import co.edu.agrovalleconnect.model.NotificacionPedido;
import org.springframework.data.jpa.repository.JpaRepository;

/** Persistencia de notificaciones de despacho. */
public interface NotificacionPedidoRepository extends JpaRepository<NotificacionPedido, Long> {}

package co.edu.agrovalleconnect.service;

import co.edu.agrovalleconnect.dto.PedidoCrearDTO;
import co.edu.agrovalleconnect.dto.PedidoRespuestaDTO;
import co.edu.agrovalleconnect.event.PedidoConfirmadoEvent;
import co.edu.agrovalleconnect.exception.PedidoNoEncontradoException;
import co.edu.agrovalleconnect.exception.StockInsuficienteException;
import co.edu.agrovalleconnect.model.DetallePedido;
import co.edu.agrovalleconnect.model.EstadoPedido;
import co.edu.agrovalleconnect.model.Pedido;
import co.edu.agrovalleconnect.model.Producto;
import co.edu.agrovalleconnect.repository.CompradorRepository;
import co.edu.agrovalleconnect.repository.PedidoRepository;
import co.edu.agrovalleconnect.repository.ProductoRepository;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Reglas de pedido, reserva de stock y publicación del evento de despacho. */
@Service
@Transactional(readOnly = true)
public class PedidoServiceImpl implements PedidoService {

  private final PedidoRepository pedidoRepository;
  private final CompradorRepository compradorRepository;
  private final ProductoRepository productoRepository;
  private final ApplicationEventPublisher eventPublisher;

  public PedidoServiceImpl(
      final PedidoRepository pedidoRepository,
      final CompradorRepository compradorRepository,
      final ProductoRepository productoRepository,
      final ApplicationEventPublisher eventPublisher) {
    this.pedidoRepository = pedidoRepository;
    this.compradorRepository = compradorRepository;
    this.productoRepository = productoRepository;
    this.eventPublisher = eventPublisher;
  }

  /** Consolida lotes existentes y congela sus precios sin reservar todavía inventario. */
  @Override
  @Transactional
  public PedidoRespuestaDTO crear(final PedidoCrearDTO solicitud, final Long compradorId) {
    if (solicitud.items().isEmpty()) {
      throw new IllegalArgumentException("El pedido debe contener al menos un producto");
    }
    Pedido pedido = new Pedido();
    pedido.setComprador(
        compradorRepository
            .findById(compradorId)
            .orElseThrow(() -> new IllegalArgumentException("No existe el comprador")));
    Set<Long> productosIncluidos = new HashSet<>();
    for (var item : solicitud.items()) {
      if (item.cantidadKg() == null || item.cantidadKg().signum() <= 0) {
        throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
      }
      if (!productosIncluidos.add(item.productoId())) {
        throw new IllegalArgumentException("Un producto solo puede aparecer una vez en el pedido");
      }
      Producto producto =
          productoRepository
              .findById(item.productoId())
              .orElseThrow(
                  () -> new IllegalArgumentException("No existe el producto " + item.productoId()));
      if (!"DISPONIBLE".equals(producto.getEstado())
          || producto.getCantidadKg().compareTo(item.cantidadKg()) < 0) {
        throw new StockInsuficienteException(producto.getId());
      }
      DetallePedido detalle = new DetallePedido();
      detalle.setProducto(producto);
      detalle.setCantidadKg(item.cantidadKg());
      detalle.setPrecioUnitario(producto.getPrecio());
      pedido.agregarDetalle(detalle);
    }
    return PedidoRespuestaDTO.desde(pedidoRepository.save(pedido));
  }

  /** Reserva todas las líneas bajo bloqueo pesimista y confirma el pedido atómicamente. */
  @Override
  @Transactional
  public PedidoRespuestaDTO confirmar(final Long pedidoId, final Long compradorId) {
    Pedido pedido = pedidoRepository.findByIdForUpdate(pedidoId)
        .orElseThrow(() -> new PedidoNoEncontradoException(pedidoId));
    if (!pedido.getComprador().getId().equals(compradorId)) {
      throw new IllegalArgumentException("El pedido pertenece a otro comprador");
    }
    if (pedido.getEstado() != EstadoPedido.CREADO) {
      throw new IllegalArgumentException("El pedido ya fue confirmado");
    }
    var detallesOrdenados =
        pedido.getDetalles().stream()
            .sorted(Comparator.comparing(detalle -> detalle.getProducto().getId()))
            .toList();
    for (DetallePedido detalle : detallesOrdenados) {
      Producto producto =
          productoRepository
              .findByIdForUpdate(detalle.getProducto().getId())
              .orElseThrow(() -> new IllegalArgumentException("El producto ya no está disponible"));
      if (!"DISPONIBLE".equals(producto.getEstado())
          || producto.getCantidadKg().compareTo(detalle.getCantidadKg()) < 0) {
        throw new StockInsuficienteException(producto.getId());
      }
    }
    for (DetallePedido detalle : detallesOrdenados) {
      Producto producto =
          productoRepository
              .findByIdForUpdate(detalle.getProducto().getId())
              .orElseThrow();
      producto.setCantidadKg(producto.getCantidadKg().subtract(detalle.getCantidadKg()));
      if (producto.getCantidadKg().signum() == 0) {
        producto.setEstado("AGOTADA");
      }
    }
    pedido.setEstado(EstadoPedido.CONFIRMADO);
    Pedido guardado = pedidoRepository.save(pedido);
    eventPublisher.publishEvent(
        new PedidoConfirmadoEvent(guardado.getId(), pedido.getComprador().getCorreo()));
    return PedidoRespuestaDTO.desde(guardado);
  }

  /** Devuelve el historial del comprador autenticado, con las líneas y precios guardados. */
  @Override
  public List<PedidoRespuestaDTO> listarPorComprador(final Long compradorId) {
    return pedidoRepository.findAllWithDetailsByCompradorId(compradorId).stream()
        .map(PedidoRespuestaDTO::desde)
        .toList();
  }
}

package co.edu.agrovalleconnect.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import co.edu.agrovalleconnect.dto.ItemPedidoDTO;
import co.edu.agrovalleconnect.dto.PedidoCrearDTO;
import co.edu.agrovalleconnect.event.PedidoConfirmadoEvent;
import co.edu.agrovalleconnect.exception.StockInsuficienteException;
import co.edu.agrovalleconnect.model.DetallePedido;
import co.edu.agrovalleconnect.model.Comprador;
import co.edu.agrovalleconnect.model.EstadoPedido;
import co.edu.agrovalleconnect.model.Pedido;
import co.edu.agrovalleconnect.model.Producto;
import co.edu.agrovalleconnect.repository.PedidoRepository;
import co.edu.agrovalleconnect.repository.CompradorRepository;
import co.edu.agrovalleconnect.repository.ProductoRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {

  @Mock private PedidoRepository pedidoRepository;
  @Mock private CompradorRepository compradorRepository;
  @Mock private ProductoRepository productoRepository;
  @Mock private ApplicationEventPublisher eventPublisher;
  @InjectMocks private PedidoServiceImpl service;

  private Producto producto(final BigDecimal cantidad) {
    Producto producto = new Producto();
    producto.setId(3L);
    producto.setNombre("Mango");
    producto.setEstado("DISPONIBLE");
    producto.setCantidadKg(cantidad);
    producto.setPrecio(new BigDecimal("2500.00"));
    return producto;
  }

  @Test
  void creaPedidoYCalculaElTotalEnServidor() {
    when(productoRepository.findById(3L)).thenReturn(Optional.of(producto(new BigDecimal("20"))));
    when(compradorRepository.findById(5L)).thenReturn(Optional.of(comprador()));
    when(pedidoRepository.save(any(Pedido.class)))
        .thenAnswer(
            invocation -> {
              Pedido pedido = invocation.getArgument(0);
              pedido.setId(10L);
              return pedido;
            });

    var respuesta =
        service.crear(
            new PedidoCrearDTO(List.of(new ItemPedidoDTO(3L, new BigDecimal("4")))),
            5L);

    assertThat(respuesta.id()).isEqualTo(10L);
    assertThat(respuesta.total()).isEqualByComparingTo("10000.00");
    assertThat(respuesta.estado()).isEqualTo("CREADO");
  }

  @Test
  void confirmaPedidoReservaInventarioYPublicaEvento() {
    Producto producto = producto(new BigDecimal("20"));
    Pedido pedido = pedidoConUnaLinea(producto, new BigDecimal("4"));
    when(pedidoRepository.findByIdForUpdate(10L)).thenReturn(Optional.of(pedido));
    when(productoRepository.findByIdForUpdate(3L)).thenReturn(Optional.of(producto));
    when(pedidoRepository.save(pedido)).thenReturn(pedido);

    var respuesta = service.confirmar(10L, 5L);

    assertThat(respuesta.estado()).isEqualTo("CONFIRMADO");
    assertThat(producto.getCantidadKg()).isEqualByComparingTo("16");
    verify(eventPublisher).publishEvent(any(PedidoConfirmadoEvent.class));
  }

  @Test
  void noReservaSiElStockCambiaAntesDeConfirmar() {
    Producto producto = producto(new BigDecimal("2"));
    Pedido pedido = pedidoConUnaLinea(producto, new BigDecimal("4"));
    when(pedidoRepository.findByIdForUpdate(10L)).thenReturn(Optional.of(pedido));
    when(productoRepository.findByIdForUpdate(3L)).thenReturn(Optional.of(producto));

    assertThatThrownBy(() -> service.confirmar(10L, 5L))
        .isInstanceOf(StockInsuficienteException.class);
    verify(eventPublisher, never()).publishEvent(any(PedidoConfirmadoEvent.class));
  }

  @Test
  void unCompradorNoPuedeConfirmarElPedidoDeOtro() {
    Pedido pedido = pedidoConUnaLinea(producto(new BigDecimal("20")), new BigDecimal("4"));
    when(pedidoRepository.findByIdForUpdate(10L)).thenReturn(Optional.of(pedido));

    assertThatThrownBy(() -> service.confirmar(10L, 6L))
        .isInstanceOf(IllegalArgumentException.class);
    verify(productoRepository, never()).findByIdForUpdate(any());
  }

  private Pedido pedidoConUnaLinea(final Producto producto, final BigDecimal cantidad) {
    Pedido pedido = new Pedido();
    pedido.setId(10L);
    pedido.setComprador(comprador());
    DetallePedido detalle = new DetallePedido();
    detalle.setProducto(producto);
    detalle.setCantidadKg(cantidad);
    detalle.setPrecioUnitario(producto.getPrecio());
    pedido.agregarDetalle(detalle);
    return pedido;
  }

  private Comprador comprador() {
    Comprador comprador = new Comprador();
    comprador.setId(5L);
    comprador.setCorreo("comprador@example.com");
    return comprador;
  }
}

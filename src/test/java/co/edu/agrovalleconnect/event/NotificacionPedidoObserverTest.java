package co.edu.agrovalleconnect.event;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import co.edu.agrovalleconnect.model.NotificacionPedido;
import co.edu.agrovalleconnect.repository.NotificacionPedidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class NotificacionPedidoObserverTest {

  @Mock private NotificacionPedidoRepository repository;
  @InjectMocks private NotificacionPedidoObserver observer;

  @Test
  void almacenaLaNotificacionDespuesDeLaConfirmacionDelPedido() {
    when(repository.save(any(NotificacionPedido.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

    observer.alConfirmar(new PedidoConfirmadoEvent(12L, "comprador@example.com"));

    ArgumentCaptor<NotificacionPedido> captor = ArgumentCaptor.forClass(NotificacionPedido.class);
    verify(repository).save(captor.capture());
    org.assertj.core.api.Assertions.assertThat(captor.getValue().getPedidoId()).isEqualTo(12L);
    org.assertj.core.api.Assertions.assertThat(captor.getValue().getDestinatarioCorreo())
        .isEqualTo("comprador@example.com");
  }
}

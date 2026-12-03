package co.edu.agrovalleconnect.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import co.edu.agrovalleconnect.dto.PedidoCrearDTO;
import co.edu.agrovalleconnect.dto.PedidoRespuestaDTO;
import co.edu.agrovalleconnect.service.PedidoService;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;

class PedidoControllerTest {

  @Test
  void soloCompradorPuedeCrearPedido() {
    PedidoService service = Mockito.mock(PedidoService.class);
    PedidoController controller = new PedidoController(service);
    var respuestaPedido =
        new PedidoRespuestaDTO(10L, "CREADO", "comprador@example.com", BigDecimal.TEN, List.of());
    var compradorJwt = jwt(5L);
    when(service.crear(Mockito.any(PedidoCrearDTO.class), Mockito.eq(5L))).thenReturn(respuestaPedido);

    var respuesta = controller.crear(new PedidoCrearDTO(List.of()), compradorJwt);
    var productor = controller.crear(new PedidoCrearDTO(List.of()), jwt(null));

    assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    assertThat(productor.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
    verify(service).crear(Mockito.any(PedidoCrearDTO.class), Mockito.eq(5L));
    verify(service, never()).crear(Mockito.any(PedidoCrearDTO.class), Mockito.isNull());
  }

  @Test
  void confirmaPedidoConLaCuentaDelToken() {
    PedidoService service = Mockito.mock(PedidoService.class);
    PedidoRespuestaDTO respuestaPedido =
        new PedidoRespuestaDTO(10L, "CONFIRMADO", "comprador@example.com", BigDecimal.TEN, List.of());
    when(service.confirmar(10L, 5L)).thenReturn(respuestaPedido);

    var respuesta = new PedidoController(service).confirmar(10L, jwt(5L));

    assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(respuesta.getBody().estado()).isEqualTo("CONFIRMADO");
  }

  private Jwt jwt(final Long compradorId) {
    var builder =
        Jwt.withTokenValue("token")
            .header("alg", "HS256")
            .subject("comprador@example.com")
            .issuedAt(Instant.now())
            .expiresAt(Instant.now().plusSeconds(3600));
    if (compradorId != null) {
      builder.claim("compradorId", compradorId);
    }
    return builder.build();
  }
}

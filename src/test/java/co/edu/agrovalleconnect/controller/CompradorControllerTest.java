package co.edu.agrovalleconnect.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import co.edu.agrovalleconnect.dto.CompradorRegistroDTO;
import co.edu.agrovalleconnect.dto.CompradorRespuestaDTO;
import co.edu.agrovalleconnect.service.CompradorService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;

class CompradorControllerTest {

  @Test
  void registraCompradorConUbicacion() {
    CompradorService service = Mockito.mock(CompradorService.class);
    when(service.registrar(any(CompradorRegistroDTO.class)))
        .thenReturn(new CompradorRespuestaDTO(8L, "Comercial Valle", "900123456", "a@b.co", "Cali"));

    var respuesta = new CompradorController(service).registrar(datos());

    assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    assertThat(respuesta.getHeaders().getLocation().toString()).isEqualTo("/api/v1/compradores/8");
  }

  @Test
  void consultaCompradorPorIdentificador() {
    CompradorService service = Mockito.mock(CompradorService.class);
    var comprador = new CompradorRespuestaDTO(8L, "Comercial Valle", "900123456", "a@b.co", "Cali");
    when(service.consultarPorId(8L)).thenReturn(comprador);

    var respuesta = new CompradorController(service).consultar(8L, tokenComprador(8L));

    assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(respuesta.getBody()).isEqualTo(comprador);
  }

  @Test
  void impideConsultarPerfilDeOtroComprador() {
    CompradorService service = Mockito.mock(CompradorService.class);

    var respuesta = new CompradorController(service).consultar(9L, tokenComprador(8L));

    assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
    Mockito.verifyNoInteractions(service);
  }

  private Jwt tokenComprador(final Long compradorId) {
    return Jwt.withTokenValue("token")
        .header("alg", "HS256")
        .claim("compradorId", compradorId)
        .build();
  }

  private CompradorRegistroDTO datos() {
    return new CompradorRegistroDTO(
        "Comercial Valle", "900123456", "a@b.co", "secreto123", "Calle 1", "Cali");
  }
}

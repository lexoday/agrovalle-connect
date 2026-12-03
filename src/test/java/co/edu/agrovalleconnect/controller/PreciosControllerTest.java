package co.edu.agrovalleconnect.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import co.edu.agrovalleconnect.dto.PrecioPromedioDTO;
import co.edu.agrovalleconnect.service.ProductoService;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;

class PreciosControllerTest {

  @Test
  void devuelveElPrecioPromedioSolicitado() {
    ProductoService service = Mockito.mock(ProductoService.class);
    var esperado = new PrecioPromedioDTO("Dagua", "Frutas", 30, new BigDecimal("2500.00"));
    when(service.promedio("Dagua", "Frutas", 30)).thenReturn(esperado);

    var respuesta = new PreciosController(service).promedio("Dagua", "Frutas", 30);

    assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(respuesta.getBody()).isEqualTo(esperado);
  }
}

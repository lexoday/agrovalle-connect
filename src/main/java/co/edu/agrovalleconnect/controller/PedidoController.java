package co.edu.agrovalleconnect.controller;

import co.edu.agrovalleconnect.dto.PedidoCrearDTO;
import co.edu.agrovalleconnect.dto.PedidoRespuestaDTO;
import co.edu.agrovalleconnect.service.PedidoService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** API de pedidos autenticados. */
@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoController {

  private final PedidoService pedidoService;

  public PedidoController(final PedidoService pedidoService) {
    this.pedidoService = pedidoService;
  }

  /** Consolida productos en un pedido en estado CREADO. */
  @PostMapping
  public ResponseEntity<PedidoRespuestaDTO> crear(
      @Valid @RequestBody final PedidoCrearDTO solicitud,
      @AuthenticationPrincipal final Jwt jwt) {
    Long compradorId = idComprador(jwt);
    if (compradorId == null) {
      return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
    PedidoRespuestaDTO pedido = pedidoService.crear(solicitud, compradorId);
    return ResponseEntity.created(URI.create("/api/v1/pedidos/" + pedido.id())).body(pedido);
  }

  /** Confirma el pedido, reserva stock y dispara el evento Observer. */
  @PostMapping("/{id}/confirmar")
  public ResponseEntity<PedidoRespuestaDTO> confirmar(
      @PathVariable final Long id, @AuthenticationPrincipal final Jwt jwt) {
    Long compradorId = idComprador(jwt);
    if (compradorId == null) {
      return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
    return ResponseEntity.ok(pedidoService.confirmar(id, compradorId));
  }

  /** Lista solo los pedidos que pertenecen al comprador autenticado. */
  @GetMapping("/mis-pedidos")
  public ResponseEntity<List<PedidoRespuestaDTO>> misPedidos(
      @AuthenticationPrincipal final Jwt jwt) {
    Long compradorId = idComprador(jwt);
    if (compradorId == null) {
      return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
    return ResponseEntity.ok(pedidoService.listarPorComprador(compradorId));
  }

  private Long idComprador(final Jwt jwt) {
    Object claim = jwt.getClaim("compradorId");
    return claim instanceof Number id ? id.longValue() : null;
  }
}

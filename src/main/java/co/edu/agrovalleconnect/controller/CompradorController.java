package co.edu.agrovalleconnect.controller;

import co.edu.agrovalleconnect.dto.CompradorRegistroDTO;
import co.edu.agrovalleconnect.dto.CompradorRespuestaDTO;
import co.edu.agrovalleconnect.service.CompradorService;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Registro de compradores urbanos. */
@RestController
@RequestMapping("/api/v1/compradores")
public class CompradorController {

  private final CompradorService compradorService;

  public CompradorController(final CompradorService compradorService) {
    this.compradorService = compradorService;
  }

  /** Crea una cuenta de comprador y devuelve su URI de consulta. */
  @PostMapping
  public ResponseEntity<CompradorRespuestaDTO> registrar(
      @Valid @RequestBody final CompradorRegistroDTO dto) {
    CompradorRespuestaDTO comprador = compradorService.registrar(dto);
    return ResponseEntity.created(URI.create("/api/v1/compradores/" + comprador.id()))
        .body(comprador);
  }

  /** Devuelve el perfil solo al comprador autenticado que es su propietario. */
  @GetMapping("/{id}")
  public ResponseEntity<CompradorRespuestaDTO> consultar(
      @PathVariable final Long id, @AuthenticationPrincipal final Jwt jwt) {
    Object claim = jwt.getClaim("compradorId");
    if (!(claim instanceof Number compradorId) || id.longValue() != compradorId.longValue()) {
      return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
    return ResponseEntity.ok(compradorService.consultarPorId(id));
  }
}

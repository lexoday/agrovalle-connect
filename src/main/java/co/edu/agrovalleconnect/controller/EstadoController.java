package co.edu.agrovalleconnect.controller;

import java.time.Instant;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint de disponibilidad utilizado por el proveedor de despliegue. */
@RestController
@RequestMapping("/api/v1/estado")
public class EstadoController {

  private final DataSource dataSource;

  public EstadoController(final DataSource dataSource) {
    this.dataSource = dataSource;
  }

  /** Devuelve 200 solo cuando la aplicación puede alcanzar PostgreSQL. */
  @GetMapping
  public ResponseEntity<Map<String, Object>> estado() {
    try (var connection = dataSource.getConnection();
        var statement = connection.createStatement();
        var result = statement.executeQuery("SELECT 1")) {
      result.next();
      return ResponseEntity.ok(Map.of("estado", "UP", "database", "UP", "timestamp", Instant.now()));
    } catch (Exception exception) {
      return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
          .body(Map.of("estado", "DOWN", "database", "DOWN", "timestamp", Instant.now()));
    }
  }
}

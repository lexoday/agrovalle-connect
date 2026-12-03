package co.edu.agrovalleconnect.controller;

import co.edu.agrovalleconnect.dto.PrecioPromedioDTO;
import co.edu.agrovalleconnect.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Consultas de inteligencia de mercado. */
@RestController
@RequestMapping("/api/v1/precios")
public class PreciosController {

  private final ProductoService productoService;

  public PreciosController(final ProductoService productoService) {
    this.productoService = productoService;
  }

  /** Promedio de precios en una ventana de hasta 365 días. */
  @GetMapping("/promedio")
  public ResponseEntity<PrecioPromedioDTO> promedio(
      @RequestParam final String municipio,
      @RequestParam final String categoria,
      @RequestParam(defaultValue = "30") final int dias) {
    return ResponseEntity.ok(productoService.promedio(municipio, categoria, dias));
  }
}

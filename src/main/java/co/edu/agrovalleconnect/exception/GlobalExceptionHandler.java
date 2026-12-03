package co.edu.agrovalleconnect.exception;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Manejo centralizado de errores de la API. */
@RestControllerAdvice
public class GlobalExceptionHandler {

  /** Correo repetido: 409. */
  @ExceptionHandler(CorreoDuplicadoException.class)
  public ResponseEntity<Map<String, String>> handleCorreo(final CorreoDuplicadoException ex) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", ex.getMessage()));
  }

  /** Correo o NIT de comprador repetido: 409. */
  @ExceptionHandler(CompradorDuplicadoException.class)
  public ResponseEntity<Map<String, String>> handleCompradorDuplicado(
      final CompradorDuplicadoException ex) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", ex.getMessage()));
  }

  /** Credenciales inválidas: 401. */
  @ExceptionHandler(CredencialesInvalidasException.class)
  public ResponseEntity<Map<String, String>> handleCredenciales(
      final CredencialesInvalidasException ex) {
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", ex.getMessage()));
  }

  /** Cédula repetida: 409. */
  @ExceptionHandler(CedulaDuplicadaException.class)
  public ResponseEntity<Map<String, String>> handleCedula(final CedulaDuplicadaException ex) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", ex.getMessage()));
  }

  /** Productor inexistente: 404. */
  @ExceptionHandler(ProductorNoEncontradoException.class)
  public ResponseEntity<Map<String, String>> handleNoEncontrado(
      final ProductorNoEncontradoException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
  }

  /** Pedido inexistente: 404. */
  @ExceptionHandler(PedidoNoEncontradoException.class)
  public ResponseEntity<Map<String, String>> handlePedidoNoEncontrado(
      final PedidoNoEncontradoException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
  }

  /** Comprador inexistente: 404. */
  @ExceptionHandler(CompradorNoEncontradoException.class)
  public ResponseEntity<Map<String, String>> handleCompradorNoEncontrado(
      final CompradorNoEncontradoException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
  }

  /** Stock no disponible: 409. */
  @ExceptionHandler(StockInsuficienteException.class)
  public ResponseEntity<Map<String, String>> handleStockInsuficiente(
      final StockInsuficienteException ex) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", ex.getMessage()));
  }

  /** Validación de campos: 400. */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, String>> handleValidacion(
      final MethodArgumentNotValidException ex) {
    String mensaje = ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
    return ResponseEntity.badRequest().body(Map.of("error", mensaje));
  }

  /** Argumento de negocio inválido (por ejemplo, municipio sin tarifa): 400. */
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Map<String, String>> handleArgumento(final IllegalArgumentException ex) {
    return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
  }
}

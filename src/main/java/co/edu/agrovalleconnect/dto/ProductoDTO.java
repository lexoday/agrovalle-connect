package co.edu.agrovalleconnect.dto;

import co.edu.agrovalleconnect.model.Producto;
import java.math.BigDecimal;

/** Datos de salida de un producto. */
public record ProductoDTO(
    Long id,
    String nombre,
    String categoria,
    String municipio,
    BigDecimal precio,
    BigDecimal cantidadKg,
    Long productorId,
    String productorNombre,
    String nombreFinca) {

  /** Constructor compatible con los campos básicos usados por clientes anteriores. */
  public ProductoDTO(
      final Long id,
      final String nombre,
      final String categoria,
      final String municipio,
      final BigDecimal precio,
      final BigDecimal cantidadKg) {
    this(id, nombre, categoria, municipio, precio, cantidadKg, null, null, null);
  }

  /** Construye el DTO a partir de la entidad. */
  public static ProductoDTO desde(final Producto p) {
    var productor = p.getProductor();
    return new ProductoDTO(
        p.getId(),
        p.getNombre(),
        p.getCategoria().getNombre(),
        p.getMunicipio().getNombre(),
        p.getPrecio(),
        p.getCantidadKg(),
        productor == null ? null : productor.getId(),
        productor == null ? null : productor.getNombre(),
        productor == null ? null : productor.getNombreFinca());
  }
}

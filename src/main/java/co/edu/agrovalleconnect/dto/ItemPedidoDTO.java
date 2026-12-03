package co.edu.agrovalleconnect.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

/** Producto y cantidad solicitados en una línea del pedido. */
public record ItemPedidoDTO(
    @NotNull @Positive Long productoId,
    @NotNull @DecimalMin(value = "0.01") BigDecimal cantidadKg) {}

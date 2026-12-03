package co.edu.agrovalleconnect.dto;

import java.math.BigDecimal;

/** Resumen de precio promedio por ubicación y categoría. */
public record PrecioPromedioDTO(
    String municipio, String categoria, int dias, BigDecimal precioPromedio) {}

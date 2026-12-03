package co.edu.agrovalleconnect.dto;

import co.edu.agrovalleconnect.model.Comprador;

/** Respuesta pública del registro de comprador, sin contraseña ni hash. */
public record CompradorRespuestaDTO(Long id, String razonSocial, String nit, String correo, String ciudad) {
  public static CompradorRespuestaDTO desde(final Comprador comprador) {
    return new CompradorRespuestaDTO(
        comprador.getId(), comprador.getRazonSocial(), comprador.getNit(),
        comprador.getCorreo(), comprador.getCiudad());
  }
}

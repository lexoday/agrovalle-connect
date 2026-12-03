package co.edu.agrovalleconnect.service;

import co.edu.agrovalleconnect.dto.CompradorRegistroDTO;
import co.edu.agrovalleconnect.dto.CompradorRespuestaDTO;

/** Operaciones de negocio para compradores urbanos. */
public interface CompradorService {
  CompradorRespuestaDTO registrar(CompradorRegistroDTO dto);

  CompradorRespuestaDTO consultarPorId(Long id);
}

package co.edu.agrovalleconnect.service;

import co.edu.agrovalleconnect.dto.CompradorRegistroDTO;
import co.edu.agrovalleconnect.dto.CompradorRespuestaDTO;
import co.edu.agrovalleconnect.exception.CompradorDuplicadoException;
import co.edu.agrovalleconnect.exception.CompradorNoEncontradoException;
import co.edu.agrovalleconnect.model.Comprador;
import co.edu.agrovalleconnect.repository.CompradorRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Registro de compradores con contraseña BCrypt y claves únicas. */
@Service
@Transactional(readOnly = true)
public class CompradorServiceImpl implements CompradorService {

  private final CompradorRepository repository;
  private final PasswordEncoder passwordEncoder;

  public CompradorServiceImpl(
      final CompradorRepository repository, final PasswordEncoder passwordEncoder) {
    this.repository = repository;
    this.passwordEncoder = passwordEncoder;
  }

  /** Registra un comprador comprobando NIT y correo antes de persistir. */
  @Override
  @Transactional
  public CompradorRespuestaDTO registrar(final CompradorRegistroDTO dto) {
    if (repository.existsByNit(dto.nit())) {
      throw new CompradorDuplicadoException("El NIT ya está registrado");
    }
    if (repository.existsByCorreo(dto.correo())) {
      throw new CompradorDuplicadoException("El correo ya está registrado");
    }
    Comprador comprador = new Comprador();
    comprador.setRazonSocial(dto.razonSocial());
    comprador.setNit(dto.nit());
    comprador.setCorreo(dto.correo());
    comprador.setPasswordHash(passwordEncoder.encode(dto.password()));
    comprador.setDireccion(dto.direccion());
    comprador.setCiudad(dto.ciudad());
    return CompradorRespuestaDTO.desde(repository.save(comprador));
  }

  /** Consulta el perfil público de un comprador por identificador. */
  @Override
  public CompradorRespuestaDTO consultarPorId(final Long id) {
    return repository
        .findById(id)
        .map(CompradorRespuestaDTO::desde)
        .orElseThrow(() -> new CompradorNoEncontradoException(id));
  }
}

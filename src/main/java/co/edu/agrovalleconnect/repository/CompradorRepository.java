package co.edu.agrovalleconnect.repository;

import co.edu.agrovalleconnect.model.Comprador;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Acceso a compradores urbanos. */
public interface CompradorRepository extends JpaRepository<Comprador, Long> {
  boolean existsByNit(String nit);

  boolean existsByCorreo(String correo);

  Optional<Comprador> findByCorreoIgnoreCase(String correo);
}

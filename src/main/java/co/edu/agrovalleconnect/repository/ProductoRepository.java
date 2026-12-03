package co.edu.agrovalleconnect.repository;

import co.edu.agrovalleconnect.model.Producto;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

/** Acceso a datos de productos. */
public interface ProductoRepository extends JpaRepository<Producto, Long> {

  boolean existsByNombreIgnoreCase(String nombre);

  List<Producto> findByMunicipioNombreIgnoreCaseAndCategoriaNombreIgnoreCase(
      String municipio, String categoria);

  List<Producto> findByMunicipioNombreIgnoreCase(String municipio);

  List<Producto> findByCategoriaNombreIgnoreCase(String categoria);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select p from Producto p where p.id = :id")
  Optional<Producto> findByIdForUpdate(@Param("id") Long id);

  @Query("select avg(p.precio) from Producto p where "
      + "lower(p.municipio.nombre) = lower(:municipio) and "
      + "lower(p.categoria.nombre) = lower(:categoria) and p.fechaPublicacion >= :desde")
  BigDecimal promedioPrecio(
      @Param("municipio") String municipio,
      @Param("categoria") String categoria,
      @Param("desde") LocalDateTime desde);
}

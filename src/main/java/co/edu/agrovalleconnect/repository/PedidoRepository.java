package co.edu.agrovalleconnect.repository;

import co.edu.agrovalleconnect.model.Pedido;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/** Acceso a pedidos y sus detalles. */
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select p from Pedido p where p.id = :id")
  Optional<Pedido> findByIdForUpdate(@Param("id") Long id);

  @Query(
      "select distinct p from Pedido p left join fetch p.detalles d "
          + "left join fetch d.producto where p.comprador.id = :compradorId "
          + "order by p.fechaCreacion desc, p.id desc")
  List<Pedido> findAllWithDetailsByCompradorId(@Param("compradorId") Long compradorId);
}

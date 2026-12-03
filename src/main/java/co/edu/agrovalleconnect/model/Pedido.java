package co.edu.agrovalleconnect.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Pedido asociado a una cuenta de comprador autenticada. */
@Entity
@Table(name = "pedidos")
public class Pedido {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_pedido")
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "id_comprador", nullable = false)
  private Comprador comprador;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private EstadoPedido estado = EstadoPedido.CREADO;

  @Column(name = "fecha_creacion", nullable = false)
  private LocalDateTime fechaCreacion = LocalDateTime.now();

  @OneToMany(
      mappedBy = "pedido",
      cascade = CascadeType.ALL,
      orphanRemoval = true,
      fetch = FetchType.LAZY)
  private List<DetallePedido> detalles = new ArrayList<>();


  public Long getId() {
    return id;
  }

  public void setId(final Long id) {
    this.id = id;
  }

  public Comprador getComprador() {
    return comprador;
  }

  public void setComprador(final Comprador comprador) {
    this.comprador = comprador;
  }

  public EstadoPedido getEstado() {
    return estado;
  }

  public void setEstado(final EstadoPedido estado) {
    this.estado = estado;
  }

  public LocalDateTime getFechaCreacion() {
    return fechaCreacion;
  }


  public void setFechaCreacion(final LocalDateTime fechaCreacion) {
    this.fechaCreacion = fechaCreacion;
  }

  public List<DetallePedido> getDetalles() {
    return detalles;
  }


  public void agregarDetalle(final DetallePedido detalle) {
    detalles.add(detalle);
    detalle.setPedido(this);
  }
}

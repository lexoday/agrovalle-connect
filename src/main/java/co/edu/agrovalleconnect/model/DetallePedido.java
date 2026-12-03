package co.edu.agrovalleconnect.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

/** Línea de pedido que conserva el precio acordado al momento de crearla. */
@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_detalle")
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "id_pedido", nullable = false)
  private Pedido pedido;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "id_oferta", nullable = false)
  private Producto producto;

  @Column(name = "cantidad_kg", nullable = false, precision = 10, scale = 2)
  private BigDecimal cantidadKg;

  @Column(name = "precio_unitario", nullable = false, precision = 12, scale = 2)
  private BigDecimal precioUnitario;


  public Long getId() {
    return id;
  }

  public Pedido getPedido() {
    return pedido;
  }

  public void setPedido(final Pedido pedido) {
    this.pedido = pedido;
  }

  public Producto getProducto() {
    return producto;
  }

  public void setProducto(final Producto producto) {
    this.producto = producto;
  }

  public BigDecimal getCantidadKg() {
    return cantidadKg;
  }

  public void setCantidadKg(final BigDecimal cantidadKg) {
    this.cantidadKg = cantidadKg;
  }

  public BigDecimal getPrecioUnitario() {
    return precioUnitario;
  }

  public void setPrecioUnitario(final BigDecimal precioUnitario) {
    this.precioUnitario = precioUnitario;
  }
}

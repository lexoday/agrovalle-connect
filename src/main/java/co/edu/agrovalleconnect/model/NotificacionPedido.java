package co.edu.agrovalleconnect.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/** Notificación en cola creada al confirmar un pedido. */
@Entity
@Table(name = "notificaciones_pedido")
public class NotificacionPedido {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_notificacion")
  private Long id;

  @Column(name = "id_pedido", nullable = false)
  private Long pedidoId;

  @Column(name = "destinatario_correo", nullable = false, length = 120)
  private String destinatarioCorreo;

  @Column(nullable = false, length = 20)
  private String estado = "PENDIENTE";

  @Column(nullable = false, length = 300)
  private String mensaje;

  @Column(name = "fecha_creacion", nullable = false)
  private LocalDateTime fechaCreacion = LocalDateTime.now();


  public Long getId() {
    return id;
  }

  public Long getPedidoId() {
    return pedidoId;
  }

  public void setPedidoId(final Long pedidoId) {
    this.pedidoId = pedidoId;
  }

  public String getDestinatarioCorreo() {
    return destinatarioCorreo;
  }

  public void setDestinatarioCorreo(final String destinatarioCorreo) {
    this.destinatarioCorreo = destinatarioCorreo;
  }

  public String getEstado() {
    return estado;
  }

  public void setEstado(final String estado) {
    this.estado = estado;
  }

  public String getMensaje() {
    return mensaje;
  }

  public void setMensaje(final String mensaje) {
    this.mensaje = mensaje;
  }

  public LocalDateTime getFechaCreacion() {
    return fechaCreacion;
  }

  public void setFechaCreacion(final LocalDateTime fechaCreacion) {
    this.fechaCreacion = fechaCreacion;
  }
}

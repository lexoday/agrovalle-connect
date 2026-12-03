package co.edu.agrovalleconnect.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Comprador urbano registrado en AgroValle Connect. */
@Entity
@Table(name = "compradores")
public class Comprador {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_comprador")
  private Long id;

  @Column(name = "razon_social", nullable = false, length = 160)
  private String razonSocial;

  @Column(nullable = false, unique = true, length = 20)
  private String nit;

  @Column(nullable = false, unique = true, length = 120)
  private String correo;

  @Column(name = "password_hash", nullable = false, length = 100)
  private String passwordHash;

  @Column(nullable = false, length = 180)
  private String direccion;

  @Column(nullable = false, length = 80)
  private String ciudad;


  public Long getId() {
    return id;
  }

  public void setId(final Long id) {
    this.id = id;
  }

  public String getRazonSocial() {
    return razonSocial;
  }

  public void setRazonSocial(final String razonSocial) {
    this.razonSocial = razonSocial;
  }

  public String getNit() {
    return nit;
  }

  public void setNit(final String nit) {
    this.nit = nit;
  }

  public String getCorreo() {
    return correo;
  }

  public void setCorreo(final String correo) {
    this.correo = correo;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public void setPasswordHash(final String passwordHash) {
    this.passwordHash = passwordHash;
  }

  public String getDireccion() {
    return direccion;
  }

  public void setDireccion(final String direccion) {
    this.direccion = direccion;
  }

  public String getCiudad() {
    return ciudad;
  }

  public void setCiudad(final String ciudad) {
    this.ciudad = ciudad;
  }
}

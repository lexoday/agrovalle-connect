package co.edu.agrovalleconnect.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Datos necesarios para registrar un comprador comercial. */
public record CompradorRegistroDTO(
    @NotBlank @Size(max = 160) String razonSocial,
    @NotBlank @Size(max = 20) String nit,
    @NotBlank @Email @Size(max = 120) String correo,
    @NotBlank @Size(min = 8, max = 72) String password,
    @NotBlank @Size(max = 180) String direccion,
    @NotBlank @Size(max = 80) String ciudad) {}

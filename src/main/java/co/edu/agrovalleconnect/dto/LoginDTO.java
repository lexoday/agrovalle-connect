package co.edu.agrovalleconnect.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** Credenciales de acceso. */
public record LoginDTO(@NotBlank @Email String correo, @NotBlank String password) {}

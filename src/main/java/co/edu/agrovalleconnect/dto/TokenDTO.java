package co.edu.agrovalleconnect.dto;

/** Token bearer entregado al usuario autenticado. */
public record TokenDTO(String accessToken, String tokenType, long expiresIn) {}

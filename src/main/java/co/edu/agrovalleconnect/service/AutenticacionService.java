package co.edu.agrovalleconnect.service;

import co.edu.agrovalleconnect.dto.LoginDTO;
import co.edu.agrovalleconnect.dto.TokenDTO;
import co.edu.agrovalleconnect.exception.CredencialesInvalidasException;
import co.edu.agrovalleconnect.repository.ProductorRepository;
import co.edu.agrovalleconnect.repository.CompradorRepository;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Valida credenciales y emite tokens JWT con expiración. */
@Service
@Transactional(readOnly = true)
public class AutenticacionService {

  private static final long TOKEN_TTL_SECONDS = 3600;
  private final ProductorRepository productorRepository;
  private final CompradorRepository compradorRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtEncoder jwtEncoder;

  public AutenticacionService(
      final ProductorRepository productorRepository,
      final CompradorRepository compradorRepository,
      final PasswordEncoder passwordEncoder,
      final JwtEncoder jwtEncoder) {
    this.productorRepository = productorRepository;
    this.compradorRepository = compradorRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtEncoder = jwtEncoder;
  }

  /** Autentica un productor y devuelve un bearer token firmado. */
  public TokenDTO iniciarSesion(final LoginDTO credenciales) {
    var productor = productorRepository.findByCorreoIgnoreCase(credenciales.correo());
    if (productor.isPresent()
        && passwordEncoder.matches(credenciales.password(), productor.get().getPasswordHash())) {
      return emitirToken(productor.get().getCorreo(), productor.get().getId(), null, "PRODUCTOR");
    }
    var comprador = compradorRepository.findByCorreoIgnoreCase(credenciales.correo());
    if (comprador.isPresent()
        && passwordEncoder.matches(credenciales.password(), comprador.get().getPasswordHash())) {
      return emitirToken(comprador.get().getCorreo(), null, comprador.get().getId(), "COMPRADOR");
    }
    throw new CredencialesInvalidasException();
  }

  private TokenDTO emitirToken(
      final String correo,
      final Long productorId,
      final Long compradorId,
      final String tipoCuenta) {
    Instant ahora = Instant.now();
    var claimsBuilder =
        JwtClaimsSet.builder()
            .issuer("agrovalle-connect")
            .issuedAt(ahora)
            .expiresAt(ahora.plus(TOKEN_TTL_SECONDS, ChronoUnit.SECONDS))
            .subject(correo)
            .claim("tipoCuenta", tipoCuenta);
    if (productorId != null) {
      claimsBuilder.claim("productorId", productorId);
    }
    if (compradorId != null) {
      claimsBuilder.claim("compradorId", compradorId);
    }
    JwtClaimsSet claims = claimsBuilder.build();
    String token =
        jwtEncoder
            .encode(
                JwtEncoderParameters.from(
                    JwsHeader.with(MacAlgorithm.HS256).build(), claims))
            .getTokenValue();
    return new TokenDTO(token, "Bearer", TOKEN_TTL_SECONDS);
  }
}

package co.edu.agrovalleconnect.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;

class SecurityConfigTest {

  private static final String SECRET = "agrovalle-test-secret-key-at-least-32-bytes-long";

  @Test
  void cifraContrasenasConBcrypt() {
    var encoder = new SecurityConfig().passwordEncoder();
    String hash = encoder.encode("clave-segura");

    assertThat(hash).startsWith("$2");
    assertThat(encoder.matches("clave-segura", hash)).isTrue();
  }

  @Test
  void firmaYValidaTokensJwtHmac() {
    SecurityConfig config = new SecurityConfig();
    var secret = config.jwtSecretKey(SECRET);
    var encoder = config.jwtEncoder(secret);
    var decoder = config.jwtDecoder(secret);
    Instant now = Instant.now();
    var claims =
        JwtClaimsSet.builder()
            .subject("productor@example.com")
            .issuedAt(now)
            .expiresAt(now.plusSeconds(3600))
            .build();
    var header = org.springframework.security.oauth2.jwt.JwsHeader.with(MacAlgorithm.HS256).build();

    String token = encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();

    assertThat(decoder.decode(token).getSubject()).isEqualTo("productor@example.com");
  }

  @Test
  void rechazaClavesJwtCortas() {
    assertThatThrownBy(() -> new SecurityConfig().jwtSecretKey("corta"))
        .isInstanceOf(IllegalArgumentException.class);
  }
}

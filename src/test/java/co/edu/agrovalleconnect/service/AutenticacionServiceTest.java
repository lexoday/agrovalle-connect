package co.edu.agrovalleconnect.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import co.edu.agrovalleconnect.dto.LoginDTO;
import co.edu.agrovalleconnect.model.Comprador;
import co.edu.agrovalleconnect.exception.CredencialesInvalidasException;
import co.edu.agrovalleconnect.model.Productor;
import co.edu.agrovalleconnect.repository.CompradorRepository;
import co.edu.agrovalleconnect.repository.ProductorRepository;
import java.time.Instant;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;

@ExtendWith(MockitoExtension.class)
class AutenticacionServiceTest {

  @Mock private ProductorRepository productorRepository;
  @Mock private CompradorRepository compradorRepository;
  @Mock private PasswordEncoder passwordEncoder;
  @Mock private JwtEncoder jwtEncoder;
  @InjectMocks private AutenticacionService service;

  @Test
  void emiteJwtCuandoLasCredencialesSonValidas() {
    Productor productor = new Productor();
    productor.setId(7L);
    productor.setCorreo("ana@example.com");
    productor.setPasswordHash("hash");
    when(productorRepository.findByCorreoIgnoreCase("ana@example.com"))
        .thenReturn(Optional.of(productor));
    when(passwordEncoder.matches("secreto", "hash")).thenReturn(true);
    when(jwtEncoder.encode(any(JwtEncoderParameters.class)))
        .thenReturn(
            Jwt.withTokenValue("token-firmado")
                .header("alg", "HS256")
                .subject("ana@example.com")
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600))
                .build());

    var token = service.iniciarSesion(new LoginDTO("ana@example.com", "secreto"));

    assertThat(token.accessToken()).isEqualTo("token-firmado");
    assertThat(token.tokenType()).isEqualTo("Bearer");
    assertThat(token.expiresIn()).isEqualTo(3600);
  }

  @Test
  void rechazaLaClaveIncorrecta() {
    Productor productor = new Productor();
    productor.setPasswordHash("hash");
    when(productorRepository.findByCorreoIgnoreCase("ana@example.com"))
        .thenReturn(Optional.of(productor));
    when(passwordEncoder.matches("incorrecta", "hash")).thenReturn(false);

    assertThatThrownBy(() -> service.iniciarSesion(new LoginDTO("ana@example.com", "incorrecta")))
        .isInstanceOf(CredencialesInvalidasException.class);
  }

  @Test
  void rechazaUnCorreoInexistente() {
    when(productorRepository.findByCorreoIgnoreCase("nadie@example.com"))
        .thenReturn(Optional.empty());

    assertThatThrownBy(
            () -> service.iniciarSesion(new LoginDTO("nadie@example.com", "secreto")))
        .isInstanceOf(CredencialesInvalidasException.class);
  }

  @Test
  void autenticaCompradorYEmiteJwt() {
    Comprador comprador = new Comprador();
    comprador.setId(9L);
    comprador.setCorreo("compras@example.com");
    comprador.setPasswordHash("hash-comprador");
    when(productorRepository.findByCorreoIgnoreCase("compras@example.com"))
        .thenReturn(Optional.empty());
    when(compradorRepository.findByCorreoIgnoreCase("compras@example.com"))
        .thenReturn(Optional.of(comprador));
    when(passwordEncoder.matches("secreto", "hash-comprador")).thenReturn(true);
    when(jwtEncoder.encode(any(JwtEncoderParameters.class)))
        .thenReturn(
            Jwt.withTokenValue("token-comprador")
                .header("alg", "HS256")
                .subject("compras@example.com")
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600))
                .build());

    var token = service.iniciarSesion(new LoginDTO("compras@example.com", "secreto"));

    assertThat(token.accessToken()).isEqualTo("token-comprador");
  }
}

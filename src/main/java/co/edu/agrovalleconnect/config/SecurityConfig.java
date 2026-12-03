package co.edu.agrovalleconnect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/** Configuración del codificador de contraseñas. */
@Configuration
public class SecurityConfig {

  private static final String ALGORITHM = "HmacSHA256";
  private static final int MINIMUM_JWT_SECRET_BYTES = 32;

  /** Clave para desarrollo; producción debe inyectarla desde el gestor de secretos. */
  @Bean
  public SecretKey jwtSecretKey(
      @Value("${security.jwt.secret}") final String secret) {
    byte[] secretBytes = secret.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    if (secretBytes.length < MINIMUM_JWT_SECRET_BYTES) {
      throw new IllegalArgumentException("La clave JWT debe tener al menos 32 bytes");
    }
    return new SecretKeySpec(secretBytes, ALGORITHM);
  }

  /** Bean BCrypt para cifrar contraseñas. */
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  /** Codificador de tokens JWT firmados con HS256. */
  @Bean
  public JwtEncoder jwtEncoder(final SecretKey jwtSecretKey) {
    return new NimbusJwtEncoder(new ImmutableSecret<>(jwtSecretKey));
  }

  /** Decodificador que valida firma y expiración de los tokens entrantes. */
  @Bean
  public JwtDecoder jwtDecoder(final SecretKey jwtSecretKey) {
    return NimbusJwtDecoder.withSecretKey(jwtSecretKey).macAlgorithm(MacAlgorithm.HS256).build();
  }

  /** Rutas de consulta y autenticación públicas; operaciones de escritura protegidas. */
  @Bean
  public SecurityFilterChain securityFilterChain(final HttpSecurity http) throws Exception {
    return http.csrf(csrf -> csrf.disable())
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(
            auth ->
                auth.requestMatchers(
                        "/",
                        "/index.html",
                        "/favicon.ico",
                        "/error",
                        "/api/v1/auth/register",
                        "/api/v1/auth/login",
                        "/api/v1/compradores",
                        "/api/v1/estado")
                    .permitAll()
                    .requestMatchers(
                        HttpMethod.GET,
                        "/api/v1/productos",
                        "/api/v1/precios/**",
                        "/api/v1/productores/**",
                        "/api/v1/fletes",
                        "/actuator/health")
                    .permitAll()
                    .anyRequest()
                    .authenticated())
        .oauth2ResourceServer(oauth -> oauth.jwt(Customizer.withDefaults()))
        .build();
  }
}

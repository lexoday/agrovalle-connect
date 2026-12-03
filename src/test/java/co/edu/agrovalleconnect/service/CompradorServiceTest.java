package co.edu.agrovalleconnect.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import co.edu.agrovalleconnect.dto.CompradorRegistroDTO;
import co.edu.agrovalleconnect.exception.CompradorDuplicadoException;
import co.edu.agrovalleconnect.model.Comprador;
import co.edu.agrovalleconnect.repository.CompradorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class CompradorServiceTest {

  @Mock private CompradorRepository repository;
  @Mock private PasswordEncoder passwordEncoder;
  @InjectMocks private CompradorServiceImpl service;

  @Test
  void registraCompradorYGuardaLaContrasenaCifrada() {
    when(repository.existsByNit("900123456" )).thenReturn(false);
    when(repository.existsByCorreo("compras@example.com")).thenReturn(false);
    when(passwordEncoder.encode("secreto123")).thenReturn("hash");
    when(repository.save(any(Comprador.class)))
        .thenAnswer(
            invocation -> {
              Comprador comprador = invocation.getArgument(0);
              comprador.setId(8L);
              return comprador;
            });

    var respuesta = service.registrar(datos());

    assertThat(respuesta.id()).isEqualTo(8L);
    assertThat(respuesta.correo()).isEqualTo("compras@example.com");
    verify(passwordEncoder).encode("secreto123");
  }

  @Test
  void rechazaNitDuplicadoSinGuardar() {
    when(repository.existsByNit("900123456")).thenReturn(true);

    assertThatThrownBy(() -> service.registrar(datos()))
        .isInstanceOf(CompradorDuplicadoException.class);
    verify(repository, never()).save(any(Comprador.class));
  }

  @Test
  void rechazaCorreoDuplicadoSinGuardar() {
    when(repository.existsByNit("900123456")).thenReturn(false);
    when(repository.existsByCorreo("compras@example.com")).thenReturn(true);

    assertThatThrownBy(() -> service.registrar(datos()))
        .isInstanceOf(CompradorDuplicadoException.class);
    verify(repository, never()).save(any(Comprador.class));
  }

  @Test
  void consultaPerfilPublicoDeComprador() {
    Comprador comprador = new Comprador();
    comprador.setId(8L);
    comprador.setCorreo("compras@example.com");
    when(repository.findById(8L)).thenReturn(java.util.Optional.of(comprador));

    var respuesta = service.consultarPorId(8L);

    assertThat(respuesta.id()).isEqualTo(8L);
    assertThat(respuesta.correo()).isEqualTo("compras@example.com");
  }

  private CompradorRegistroDTO datos() {
    return new CompradorRegistroDTO(
        "Comercial Valle S.A.S.",
        "900123456",
        "compras@example.com",
        "secreto123",
        "Calle 1 # 2-3",
        "Cali");
  }
}

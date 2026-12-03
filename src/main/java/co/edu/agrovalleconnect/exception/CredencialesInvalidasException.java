package co.edu.agrovalleconnect.exception;

/** Credenciales no reconocidas durante el inicio de sesión. */
public class CredencialesInvalidasException extends RuntimeException {

  public CredencialesInvalidasException() {
    super("Correo o contraseña incorrectos");
  }
}

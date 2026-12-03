package co.edu.agrovalleconnect.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class EstadoControllerTest {

  @Test
  void respondeDisponibleCuandoLaBaseResponde() throws Exception {
    DataSource dataSource = mock(DataSource.class);
    Connection connection = mock(Connection.class);
    Statement statement = mock(Statement.class);
    ResultSet resultSet = mock(ResultSet.class);
    when(dataSource.getConnection()).thenReturn(connection);
    when(connection.createStatement()).thenReturn(statement);
    when(statement.executeQuery("SELECT 1")).thenReturn(resultSet);
    when(resultSet.next()).thenReturn(true);

    var respuesta = new EstadoController(dataSource).estado();

    assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(respuesta.getBody()).containsEntry("estado", "UP");
    assertThat(respuesta.getBody()).containsEntry("database", "UP");
  }

  @Test
  void respondeNoDisponibleCuandoLaBaseFalla() throws Exception {
    DataSource dataSource = mock(DataSource.class);
    when(dataSource.getConnection()).thenThrow(new java.sql.SQLException("sin conexión"));

    var respuesta = new EstadoController(dataSource).estado();

    assertThat(respuesta.getStatusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
    assertThat(respuesta.getBody()).containsEntry("estado", "DOWN");
  }
}

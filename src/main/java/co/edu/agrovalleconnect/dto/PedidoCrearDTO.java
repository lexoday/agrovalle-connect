package co.edu.agrovalleconnect.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/** Solicitud para consolidar una o más cosechas en un pedido. */
public record PedidoCrearDTO(@NotEmpty List<@Valid ItemPedidoDTO> items) {}

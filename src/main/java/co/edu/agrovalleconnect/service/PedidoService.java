package co.edu.agrovalleconnect.service;

import co.edu.agrovalleconnect.dto.PedidoCrearDTO;
import co.edu.agrovalleconnect.dto.PedidoRespuestaDTO;
import java.util.List;

/** Operaciones de consolidación y confirmación de pedidos. */
public interface PedidoService {
  PedidoRespuestaDTO crear(PedidoCrearDTO solicitud, Long compradorId);

  PedidoRespuestaDTO confirmar(Long pedidoId, Long compradorId);

  List<PedidoRespuestaDTO> listarPorComprador(Long compradorId);
}

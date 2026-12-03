package co.edu.agrovalleconnect.service;

import co.edu.agrovalleconnect.dto.ProductoDTO;
import co.edu.agrovalleconnect.dto.ProductoRegistroDTO;
import java.util.List;
import co.edu.agrovalleconnect.dto.PrecioPromedioDTO;

/** Operaciones de negocio disponibles para el catálogo de productos. */
public interface ProductoService {

  ProductoDTO publicar(ProductoRegistroDTO dto);

  List<ProductoDTO> filtrar(String municipio, String categoria);

  PrecioPromedioDTO promedio(String municipio, String categoria, int dias);
}

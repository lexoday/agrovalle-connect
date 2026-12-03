# Especificación de requisitos del sistema

La especificación de requisitos se mantiene en [`../ieee29148-req01.md`](../ieee29148-req01.md), con requisitos prescriptivos, criterios de verificación y trazabilidad de la HU-01. El backlog ampliado se mantiene en [`../../BACKLOG.md`](../../BACKLOG.md).

## Trazabilidad ampliada del Corte 3

| HU | Requisito verificable | Evidencia local |
|---|---|---|
| HU-03 | El sistema calcula el promedio por municipio, categoría y ventana de 1 a 365 días. | `ProductoServiceTest`, `PreciosControllerTest` |
| HU-06 | El sistema autentica productores y compradores con BCrypt y emite JWT de una hora. | `AutenticacionServiceTest`, `AuthControllerTest` |
| HU-09 | El sistema registra compradores con NIT y correo únicos y contraseña BCrypt. | `CompradorServiceTest`, `CompradorControllerTest` |
| HU-10 | El comprador autenticado crea un pedido con líneas y total calculado usando el precio capturado. | `PedidoServiceTest`, `PedidoControllerTest` |
| HU-11 | El sistema confirma el pedido, reserva stock con bloqueo transaccional y publica un evento posterior al commit. | `PedidoServiceTest`, `NotificacionPedidoObserverTest`; recorrido local sobre PostgreSQL |

Los requisitos funcionales de HU-01 permanecen detallados en [`../ieee29148-req01.md`](../ieee29148-req01.md). La medición de rendimiento indicada allí sigue pendiente de un ensayo de carga.

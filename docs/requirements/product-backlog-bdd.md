# Product backlog BDD

Los 15 elementos mantienen los Story Points, prioridad MoSCoW, contexto y criterios completos en [`../../BACKLOG.md`](../../BACKLOG.md). Aquí se normaliza al menos un escenario Given-When-Then verificable por historia. “En backlog” significa que no se afirma su implementación en el producto actual.

| HU | Historia | MoSCoW | SP | Estado en esta entrega |
|---|---|---:|---:|---|
| HU-01 | Registro de agricultores | Must | 5 | Implementada |
| HU-02 | Publicación de cosechas | Must | 5 | Implementada |
| HU-03 | Visualización de precios promedio | Should | 8 | Implementada |
| HU-04 | Filtro por municipio y categoría | Must | 3 | Implementada |
| HU-05 | Contacto directo / mensajería | Should | 5 | En backlog |
| HU-06 | Autenticación e inicio de sesión JWT | Must | 5 | Implementada |
| HU-07 | Consulta de perfil de agricultor | Must | 2 | Implementada |
| HU-08 | Edición / cancelación de cosecha | Should | 3 | En backlog |
| HU-09 | Registro de comprador urbano | Must | 3 | Implementada |
| HU-10 | Carrito y consolidación de pedido | Must | 5 | Implementada |
| HU-11 | Confirmación y reserva de stock | Should | 5 | Implementada |
| HU-12 | Aceptación / rechazo de pedido | Should | 3 | En backlog |
| HU-13 | Trazabilidad y estado de despacho | Should | 5 | En backlog |
| HU-14 | Calificación y reseña de cosecha | Could | 3 | En backlog |
| HU-15 | Reporte de ventas por municipio | Could | 8 | En backlog |

## Escenarios de aceptación

### HU-01 — Registro de agricultores (Must, 5 SP)

- **Dado** que el correo y la cédula no están registrados, **cuando** el agricultor envía nombre, correo, cédula, municipio y contraseña a `POST /api/v1/auth/register`, **entonces** recibe `201 Created`, el productor queda persistido y la respuesta no contiene la contraseña.
- **Dado** que la cédula o el correo ya existe, **cuando** se intenta registrar de nuevo, **entonces** la API responde `409 Conflict` y no crea otro productor.

### HU-02 — Publicación de cosechas (Must, 5 SP)

- **Dado** un productor autenticado y una categoría y municipio existentes, **cuando** publica nombre, precio y cantidad positivos en `POST /api/v1/productos`, **entonces** recibe `201 Created` con `Location` y la cosecha asociada a ese productor.
- **Dado** un JWT de otro tipo de cuenta o un precio/cantidad inválidos, **cuando** intenta publicar, **entonces** la API rechaza la solicitud sin guardar la cosecha.

### HU-03 — Visualización de precios promedio (Should, 8 SP)

- **Dado** que existen publicaciones en el municipio y categoría solicitados, **cuando** el comprador consulta `GET /api/v1/precios/promedio` con una ventana de 1 a 365 días, **entonces** recibe `200 OK` con el promedio de precios de esa ventana.
- **Dado** que no hay publicaciones en la ventana, **cuando** consulta el promedio, **entonces** recibe `200 OK` con precio nulo.

### HU-04 — Filtro por municipio y categoría (Must, 3 SP)

- **Dado** un catálogo de cosechas, **cuando** el comprador solicita `GET /api/v1/productos` con municipio y categoría, **entonces** recibe únicamente las coincidencias.
- **Dado** que no se envían filtros o no existen coincidencias, **cuando** consulta el catálogo, **entonces** recibe respectivamente el catálogo o una lista vacía con `200 OK`.

### HU-05 — Contacto directo / mensajería (Should, 5 SP)

- **Dado** un comprador, productor y cosecha válidos, **cuando** el comprador envía un mensaje mediante `POST /api/v1/mensajes`, **entonces** el sistema persiste el mensaje asociado a ambos y responde `201 Created`.
- **Dado** que el productor o la cosecha no existe, **cuando** se envía el mensaje, **entonces** la API responde `404 Not Found`.

### HU-06 — Autenticación e inicio de sesión JWT (Must, 5 SP)

- **Dado** un productor o comprador registrado, **cuando** envía credenciales correctas a `POST /api/v1/auth/login`, **entonces** recibe un JWT firmado con expiración de una hora.
- **Dado** que las credenciales son incorrectas, **cuando** intenta iniciar sesión, **entonces** recibe `401 Unauthorized`; las rutas de escritura rechazan tokens ausentes o inválidos.

### HU-07 — Consulta de perfil de agricultor (Must, 2 SP)

- **Dado** que existe un productor, **cuando** se consulta `GET /api/v1/productores/{id}`, **entonces** se devuelve su perfil sin contraseña ni hash.
- **Dado** que el identificador no existe, **cuando** se consulta, **entonces** la API responde `404 Not Found`.

### HU-08 — Edición / cancelación de cosecha (Should, 3 SP)

- **Dado** que una cosecha pertenece al agricultor autenticado, **cuando** modifica precio o cantidad válidos con `PUT /api/v1/productos/{id}`, **entonces** se actualiza la publicación.
- **Dado** que la cosecha no existe, **cuando** se edita o cancela con `DELETE /api/v1/productos/{id}`, **entonces** la API responde `404 Not Found`.

### HU-09 — Registro de comprador urbano (Must, 3 SP)

- **Dado** un NIT y correo no registrados, **cuando** un negocio envía razón social, NIT, correo, contraseña, dirección y ciudad a `POST /api/v1/compradores`, **entonces** recibe `201 Created` y la contraseña queda almacenada como BCrypt.
- **Dado** un NIT o correo ya registrado, **cuando** se intenta crear la cuenta, **entonces** la API responde `409 Conflict`.

### HU-10 — Carrito y consolidación de pedido (Must, 5 SP)

- **Dado** un comprador autenticado y una o más cosechas disponibles, **cuando** consolida sus líneas mediante `POST /api/v1/pedidos`, **entonces** recibe `201 Created`, el precio queda capturado por línea y el total se calcula en el servidor.
- **Dado** una cantidad no positiva, repetición de la misma cosecha o stock insuficiente, **cuando** crea el pedido, **entonces** la API rechaza la operación sin consolidar líneas inválidas.

### HU-11 — Confirmación y reserva de stock (Should, 5 SP)

- **Dado** un pedido `CREADO` que pertenece al comprador autenticado y tiene stock suficiente, **cuando** se confirma en `POST /api/v1/pedidos/{id}/confirmar`, **entonces** el sistema reserva todas las cantidades en una transacción, marca el pedido `CONFIRMADO` y publica el evento posterior al commit.
- **Dado** que el stock ya no alcanza o el pedido pertenece a otro comprador, **cuando** se intenta confirmar, **entonces** no se aplica una reserva parcial y la API rechaza la operación.

### HU-12 — Aceptación / rechazo de pedido (Should, 3 SP)

- **Dado** un pedido pendiente asignado al agricultor, **cuando** el agricultor lo acepta o rechaza en `PATCH /api/v1/pedidos/{id}/respuesta`, **entonces** queda guardada la decisión y, si se rechaza, se libera el stock reservado.
- **Dado** un pedido ya respondido, **cuando** se intenta responder otra vez, **entonces** la API responde `409 Conflict`.

### HU-13 — Trazabilidad y estado de despacho (Should, 5 SP)

- **Dado** un pedido existente, **cuando** el comprador consulta `GET /api/v1/pedidos/{id}/estado`, **entonces** recibe su estado actual e historial de despacho.
- **Dado** que el pedido no existe, **cuando** consulta su estado, **entonces** la API responde `404 Not Found`.

### HU-14 — Calificación y reseña de cosecha (Could, 3 SP)

- **Dado** un comprador con un pedido entregado, **cuando** envía una reseña de 1 a 5 estrellas a `POST /api/v1/productos/{id}/resenas`, **entonces** la reseña queda asociada al comprador y al producto.
- **Dado** una calificación fuera del rango 1–5 o un pedido no entregado, **cuando** intenta reseñar, **entonces** el sistema rechaza la solicitud.

### HU-15 — Reporte de ventas por municipio (Could, 8 SP)

- **Dado** que existen ventas registradas, **cuando** un administrador consulta `GET /api/v1/reportes/ventas` con un municipio opcional, **entonces** recibe los totales agrupados por municipio o el municipio elegido.
- **Dado** que aún no existen ventas, **cuando** consulta el reporte, **entonces** recibe `200 OK` con totales en cero.

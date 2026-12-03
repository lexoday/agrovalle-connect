# Modelo entidad-relacion (MER)

El modelo conceptual y las cardinalidades estan desarrollados en [modelo-datos-der.md](./modelo-datos-der.md). Ese documento corresponde al esquema vigente de PostgreSQL: productores y ofertas, compradores y pedidos, y las lineas normalizadas de pedido.

El esquema se implementa mediante Flyway en `src/main/resources/db/migration/V1__schema_inicial.sql`, `V2__pedidos.sql` y `V3__notificaciones_pedido.sql`.

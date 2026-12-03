# Modelo de datos relacional en 3FN - AgroValle Connect

Este DER refleja las tablas creadas por Flyway en `src/main/resources/db/migration`. Las PK son identificadores sustitutos; catálogos, productor, comprador, pedido, línea de pedido y oferta están separados para evitar duplicar atributos descriptivos.

Versión PNG para revisión y exposición: [modelo-datos-der.png](./modelo-datos-der.png).

```mermaid
erDiagram
    MUNICIPIOS ||--o{ USUARIOS_PRODUCTORES : alberga
    MUNICIPIOS ||--o{ OFERTAS_COSECHAS : origina
    USUARIOS_PRODUCTORES ||--o{ OFERTAS_COSECHAS : publica
    CATEGORIAS ||--o{ OFERTAS_COSECHAS : clasifica
    COMPRADORES ||--o{ PEDIDOS : realiza
    PEDIDOS ||--|{ DETALLE_PEDIDO : contiene
    OFERTAS_COSECHAS ||--o{ DETALLE_PEDIDO : reserva
    PEDIDOS ||--o{ NOTIFICACIONES_PEDIDO : notifica

    MUNICIPIOS {
        BIGINT id_municipio PK
        VARCHAR nombre UK
        VARCHAR departamento
    }
    CATEGORIAS {
        BIGINT id_categoria PK
        VARCHAR nombre UK
    }
    USUARIOS_PRODUCTORES {
        BIGINT id_productor PK
        VARCHAR cedula UK
        VARCHAR nombres
        VARCHAR apellidos
        VARCHAR correo UK
        VARCHAR password_hash
        VARCHAR nombre_finca
        BIGINT id_municipio FK
        TIMESTAMP fecha_registro
    }
    OFERTAS_COSECHAS {
        BIGINT id_oferta PK
        BIGINT id_productor FK
        BIGINT id_categoria FK
        BIGINT id_municipio FK
        VARCHAR nombre_producto
        NUMERIC cantidad_kg
        NUMERIC precio_por_kg
        DATE fecha_cosecha
        VARCHAR estado
        TIMESTAMP fecha_publicacion
    }
    COMPRADORES {
        BIGINT id_comprador PK
        VARCHAR razon_social
        VARCHAR nit UK
        VARCHAR correo UK
        VARCHAR password_hash
        VARCHAR direccion
        VARCHAR ciudad
    }
    PEDIDOS {
        BIGINT id_pedido PK
        BIGINT id_comprador FK
        VARCHAR estado
        TIMESTAMP fecha_creacion
    }
    DETALLE_PEDIDO {
        BIGINT id_detalle PK
        BIGINT id_pedido FK
        BIGINT id_oferta FK
        NUMERIC cantidad_kg
        NUMERIC precio_unitario
    }
    NOTIFICACIONES_PEDIDO {
        BIGINT id_notificacion PK
        BIGINT id_pedido FK
        VARCHAR destinatario_correo
        VARCHAR estado
        VARCHAR mensaje
        TIMESTAMP fecha_creacion
    }
```

## Normalizacion

- **1FN:** las columnas almacenan valores atomicos; las lineas de pedido son filas separadas.
- **2FN:** cada tabla tiene una clave primaria simple y sus atributos dependen de ella.
- **3FN:** municipio y categoria son catalogos; la linea conserva la cantidad y el precio acordado, mientras que los datos del pedido, comprador y notificacion se guardan en sus propias tablas.

Las restricciones `UNIQUE`, `NOT NULL`, claves foraneas y checks de cantidades/precios estan declaradas en las migraciones. `detalle_pedido` impide repetir una misma oferta dentro del mismo pedido.

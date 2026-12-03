# Diagramas UML — AgroValle Connect

Los diagramas se expresan en Mermaid para renderizarse en GitHub. Se incluyen tres diagramas de secuencia, dos de colaboración, uno de componentes y uno de despliegue físico.

## 1. Secuencia: registro de productor

```mermaid
sequenceDiagram
    actor Cliente
    participant API as AuthController
    participant Servicio as ProductorService
    participant Repo as ProductorRepository
    participant DB as PostgreSQL
    Cliente->>API: POST /api/v1/auth/register
    API->>Servicio: registrar(datos)
    Servicio->>Repo: comprobar duplicados y guardar
    Repo->>DB: INSERT productor
    DB-->>Repo: productor persistido
    Repo-->>Servicio: entidad
    Servicio-->>API: ProductorRespuestaDTO
    API-->>Cliente: 201 Created + Location
```

## 2. Secuencia: inicio de sesión JWT

```mermaid
sequenceDiagram
    actor Cliente
    participant API as AuthController
    participant Auth as AutenticacionService
    participant Repo as ProductorRepository
    participant Encoder as PasswordEncoder
    participant JWT as JwtEncoder
    Cliente->>API: POST /api/v1/auth/login
    API->>Auth: iniciarSesion(credenciales)
    Auth->>Repo: findByCorreoIgnoreCase
    Repo-->>Auth: productor + password_hash
    Auth->>Encoder: matches(password, hash)
    Encoder-->>Auth: válido
    Auth->>JWT: firmar subject + productorId + expiración
    JWT-->>Auth: accessToken
    Auth-->>API: TokenDTO
    API-->>Cliente: 200 OK + Bearer token
```

## 3. Secuencia: pedido, reserva y Observer

```mermaid
sequenceDiagram
    actor Comprador
    participant API as PedidoController
    participant Servicio as PedidoService
    participant Repo as PedidoRepository
    participant Producto as ProductoRepository
    participant DB as PostgreSQL
    participant Evento as ApplicationEventPublisher
    participant Observer as NotificacionPedidoObserver
    participant NotifRepo as NotificacionPedidoRepository
    Comprador->>API: POST /api/v1/pedidos (JWT)
    API->>Servicio: crear(items, subject)
    Servicio->>Producto: validar lotes y stock
    Servicio->>Repo: guardar pedido + detalles
    Repo->>DB: INSERT pedido y líneas
    Comprador->>API: POST /{id}/confirmar (JWT)
    API->>Servicio: confirmar(id, subject)
    Servicio->>Producto: SELECT FOR UPDATE de lotes
    Servicio->>DB: reservar cantidades + confirmar
    Servicio->>Evento: publicar PedidoConfirmadoEvent
    Note over Evento,Observer: listener ejecuta después del commit
    Evento-->>Observer: pedido confirmado
    Observer->>NotifRepo: guardar notificación
    NotifRepo-->>Observer: notificación persistida
    API-->>Comprador: 200 OK + estado CONFIRMADO
```

## 4. Colaboración: registro de productor

```mermaid
flowchart LR
    C[1 Cliente HTTP] -->|1. POST datos| A[2 AuthController]
    A -->|2. registrar DTO| S[3 ProductorService]
    S -->|3. existsByCorreo / save| R[4 ProductorRepository]
    R -->|4. SQL| DB[(5 PostgreSQL)]
    DB -->|5. entidad guardada| R
    R -->|6. entidad| S
    S -->|7. DTO sin contraseña| A
    A -->|8. 201 Created| C
```

## 5. Colaboración: confirmación y notificación de pedido

```mermaid
flowchart LR
    C[1 Comprador con JWT] -->|1 confirmar pedido| PC[2 PedidoController]
    PC -->|2 id y subject| PS[3 PedidoServiceImpl]
    PS -->|3 bloqueo de inventario| PR[4 ProductoRepository]
    PR -->|4 SELECT FOR UPDATE| DB[(5 PostgreSQL)]
    PS -->|5 estado y stock dentro de transacción| DB
    PS -->|6 PedidoConfirmadoEvent| EP[7 ApplicationEventPublisher]
    EP -.->|7 AFTER_COMMIT| OBS[8 NotificacionPedidoObserver]
    PS -->|8 DTO confirmado| PC
    PC -->|9 200 OK| C
```

## 6. Componentes

```mermaid
flowchart TB
    Cliente[Cliente web / Postman] --> Controllers[Controllers REST]
    Controllers --> DTO[DTOs y validación]
    Controllers --> Services[Servicios transaccionales]
    Services --> Repositories[Repositorios Spring Data]
    Repositories --> DB[(PostgreSQL)]
    Services --> Strategy[Estrategias de flete]
    Services --> Events[ApplicationEventPublisher]
    Events -. AFTER_COMMIT .-> Observer[Observer de notificación]
    Security[Spring Security + JWT] -. protege .-> Controllers
    Flyway[Flyway migrations] --> DB
```

## 7. Despliegue físico

```mermaid
flowchart LR
    Browser[Navegador / HTTPS] -->|JSON REST| Render[Render Web Service<br/>Docker + Java 17]
    Render -->|JDBC privado| PostgreSQL[(Render o PostgreSQL administrado)]
    GitHub[GitHub Actions CD] -->|Deploy Hook| Render
    GitHub -->|Health check HTTPS| Render
```

Los diagramas de contexto previos se conservan en [`diagramas-comportamiento-componentes.md`](./diagramas-comportamiento-componentes.md); los activos PNG/SVG del diseño están en la misma carpeta.

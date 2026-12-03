# AgroValle Connect

AgroValle Connect conecta productores agrícolas del Valle del Cauca con compradores urbanos. El proyecto expone una API REST en Java 17 y Spring Boot 3, persiste datos en PostgreSQL mediante JPA y Flyway, y ofrece un cliente web para recorrer el flujo principal.

## Funcionalidades disponibles

- Registro de productores y autenticación con JWT de una hora.
- Registro de compradores comerciales por NIT, con hash BCrypt.
- Consulta pública y filtrado de cosechas por municipio y categoría.
- Publicación de cosechas protegida por JWT.
- Consulta de precio promedio por municipio y categoría.
- Creación de pedidos con varias líneas y confirmación transaccional con bloqueo de inventario.
- Evento de pedido confirmado para notificación desacoplada mediante Observer.
- Cálculo de fletes por estrategias municipales.
- Endpoint de estado de aplicación y PostgreSQL: `GET /api/v1/estado`.

## Requisitos locales

- JDK 17
- Maven 3.9 o superior
- PostgreSQL 15 o superior

Crea una base de datos llamada `agrovalle`. Copia `.env.example` a `.env`, reemplaza `DB_PASSWORD` por la contraseña de PostgreSQL de tu equipo y cambia `JWT_SECRET` por una clave local de al menos 32 caracteres. `.env` se carga al ejecutar desde la raíz del proyecto y está ignorado por Git:

```powershell
Copy-Item .env.example .env
# Edita .env y coloca tu contraseña local de PostgreSQL.
mvn spring-boot:run
```

Flyway aplica automáticamente `src/main/resources/db/migration`. Hibernate valida el esquema y no lo crea ni altera.

Para ejecutar aplicación y PostgreSQL en contenedores locales, usa `docker compose up --build`.

## API y demo

La aplicación incluye el cliente web en `/`. Flujo sugerido: registrar productor, iniciar sesión, publicar una cosecha, filtrar el catálogo, consultar promedio y crear/confirmar un pedido. El token JWT se conserva en `sessionStorage` durante la pestaña abierta.

| Método | Ruta | Acceso |
|---|---|---|
| POST | `/api/v1/auth/register` | Público |
| POST | `/api/v1/compradores` | Público |
| POST | `/api/v1/auth/login` | Público |
| GET | `/api/v1/productos?municipio=Dagua&categoria=Frutas` | Público |
| POST | `/api/v1/productos` | Bearer JWT |
| GET | `/api/v1/precios/promedio?municipio=Dagua&categoria=Frutas&dias=30` | Público |
| POST | `/api/v1/pedidos` | Bearer JWT |
| POST | `/api/v1/pedidos/{id}/confirmar` | Bearer JWT |
| GET | `/api/v1/estado` | Público |

La respuesta de login entrega `{ "accessToken": "...", "tokenType": "Bearer", "expiresIn": 3600 }`. En Postman agrega `Authorization: Bearer <accessToken>` a las rutas protegidas.

## Construcción y calidad

```powershell
mvn clean verify
mvn checkstyle:check
```

JaCoCo publica el informe en `target/site/jacoco/`; la configuración exige al menos 60% de instrucciones y ramas. GitHub Actions ejecuta CI en `main` y `develop` y en solicitudes de integración a esas ramas.

## Despliegue

El repositorio incluye `Dockerfile`, `render.yaml` y `.github/workflows/cd.yml` para Render. En Render se configura PostgreSQL y las variables `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` y `JWT_SECRET`. En GitHub se configura el secreto `RENDER_DEPLOY_HOOK` y la variable `PRODUCTION_URL`. El workflow despliega ante cambios en `main` y espera una respuesta HTTP 200 de `/api/v1/estado`.

La configuración de despliegue queda preparada, pero el despliegue real requiere esas credenciales y una URL de producción del equipo.

## GitFlow y documentación

Las historias se trabajan en ramas `feature/HU-XX`, se integran en `develop` y pasan por una rama `release/` antes de llegar a `main`. Los commits siguen Conventional Commits y SemVer. La entrega del curso, las decisiones de arquitectura, UML y métricas están en [`docs/`](./docs/).

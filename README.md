# AgroValle Connect

![CI Pipeline](https://github.com/lexoday/agrovalle-connect/actions/workflows/ci.yml/badge.svg?branch=develop)
![Java 17](https://img.shields.io/badge/Java-17-orange)
![Spring Boot 3](https://img.shields.io/badge/Spring%20Boot-3.3-brightgreen)

Plataforma web empresarial que conecta pequeños y medianos productores agrícolas del Valle del Cauca con comerciantes urbanos de Cali y sus alrededores. Permite publicar cosechas, consultar precios, tramitar pedidos y reservar inventario.

## Visión y problemática

> Para productores del Valle del Cauca que necesitan vender directamente, AgroValle Connect conecta la oferta agrícola regional con la demanda comercial urbana y mejora la visibilidad de inventarios, precios y pedidos.

La intermediación extensa reduce el margen del agricultor; la oferta de cosechas no siempre es visible en tiempo real y los despachos carecen de coordinación y trazabilidad. La plataforma busca facilitar la conexión comercial entre municipios como Dagua, Palmira, Buga, Tuluá, Caicedonia y Jamundí y compradores de Cali.

## Funcionalidades

- Registro e inicio de sesión de productores y compradores con autenticación JWT.
- Publicación de cosechas protegida por JWT y consulta pública del catálogo.
- Filtros por los 42 municipios del Valle del Cauca y categoría, más consulta de precio promedio.
- Creación y confirmación de pedidos con validación y reserva transaccional de inventario.
- Notificación desacoplada al confirmar pedidos mediante eventos de Spring.
- Cálculo de fletes por estrategias de municipio.
- Cliente web incluido en `src/main/resources/static/index.html`.
- Estado de aplicación y base de datos: `GET /api/v1/estado`.

## Equipo

| Integrante | Rol |
|---|---|
| Esteban Díaz Salcedo | Desarrollador |
| Jhor Sebastián Maturana González | Desarrollador |
| César Andrés Mosquera Mina | Desarrollador |
| Mateo Castro Pedroza | Desarrollador |

## Tecnologías y arquitectura

- Java 17, Spring Boot 3.3 y Maven.
- PostgreSQL, Spring Data JPA y migraciones Flyway.
- API REST organizada en cuatro capas: controladores/DTO, servicios, repositorios y persistencia.
- JWT y BCrypt para autenticación y protección de operaciones.
- Strategy para tarifas de flete y Observer con eventos de Spring para notificaciones.
- JUnit 5, Mockito, MockMvc, JaCoCo, Checkstyle y GitHub Actions.

## Requisitos locales

- JDK 17.
- Maven 3.9 o superior.
- PostgreSQL instalado y ejecutándose.

Crea una base de datos vacía llamada `agrovalle`, copia el archivo de ejemplo y coloca credenciales locales en `.env`:

```powershell
psql -U postgres -h localhost -p 5432 -c "CREATE DATABASE agrovalle;"
Copy-Item .env.example .env
# Edita .env y reemplaza DB_PASSWORD y JWT_SECRET.
mvn spring-boot:run
```

También puedes ejecutar `mvn clean verify` para compilar, correr las pruebas, Checkstyle y el umbral JaCoCo. Flyway aplica las migraciones de `src/main/resources/db/migration`; Hibernate valida el esquema. `.env` está excluido de Git y no debe publicarse.

Docker Compose es opcional. Si Docker está instalado, `docker compose up --build` levanta la aplicación y PostgreSQL.
Con el perfil local de Compose se cargan ocho cosechas de muestra marcadas como demo para recorrer el catálogo; esos registros no se agregan a Producción. En el catálogo, el botón **Publicar cosecha** lleva al registro de productor y, con una sesión de productor iniciada, abre el formulario para publicar.

## API principal

| Método | Ruta | Acceso |
|---|---|---|
| `POST` | `/api/v1/auth/register` | Público |
| `POST` | `/api/v1/auth/login` | Público |
| `POST` | `/api/v1/compradores` | Público |
| `GET` | `/api/v1/productos?municipio=Dagua&categoria=Frutas` | Público |
| `POST` | `/api/v1/productos` | Bearer JWT |
| `GET` | `/api/v1/precios/promedio?municipio=Dagua&categoria=Frutas&dias=30` | Público |
| `POST` | `/api/v1/pedidos` | Bearer JWT |
| `POST` | `/api/v1/pedidos/{id}/confirmar` | Bearer JWT |
| `GET` | `/api/v1/estado` | Público |

La respuesta de inicio de sesión entrega un token de tipo Bearer. En Postman o en otro cliente HTTP envía `Authorization: Bearer <accessToken>` a las rutas protegidas. Para la demostración: registrar un productor, iniciar sesión, publicar una cosecha, consultarla y revisar su precio promedio; después registrar un comprador, iniciar sesión y crear/confirmar un pedido.

## Calidad e integración continua

```powershell
mvn clean verify
mvn checkstyle:check
```

JaCoCo genera su informe en `target/site/jacoco/index.html`. Maven exige al menos 60% de cobertura de instrucciones y ramas. El workflow `CI Pipeline` ejecuta compilación, Checkstyle, pruebas y cobertura en GitHub Actions; el badge de arriba sigue `develop`.

Los hooks locales son opcionales. Para instalarlos, ejecuta `npm install`; `.husky/pre-commit` lanza `mvn -B clean verify` antes de cada commit.

**Producción en Render:** La aplicación está desplegada en [AgroValle Connect](https://agrovalle-connect-ds9f.onrender.com/). La última verificación respondió `HTTP 200` en [`/api/v1/estado`](https://agrovalle-connect-ds9f.onrender.com/api/v1/estado), con la aplicación (`estado: UP`) y PostgreSQL (`database: UP`) disponibles. El [workflow CD exitoso](https://github.com/lexoday/agrovalle-connect/actions/runs/47096788297) desplegó el commit `78e0678`. El workflow `.github/workflows/cd.yml` despliega los cambios de `main` y comprueba `/api/v1/estado`. Render usa PostgreSQL y las variables `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` y `JWT_SECRET`; GitHub Actions requiere el secreto `RENDER_DEPLOY_HOOK` y la variable `PRODUCTION_URL`. Los valores se administran en Render y GitHub y no deben publicarse en el repositorio.

## GitFlow y commits

El equipo eligió GitFlow para mantener una separación clara entre desarrollo y producción:

- Cada Historia de Usuario se trabaja en su propia rama `feature/HU-XX`.
- Las ramas feature se integran a `develop` mediante Pull Request y revisión.
- Cada incremento se estabiliza en `release/vX.Y.Z` antes de integrarse a `main`.
- `main` contiene versiones publicadas; no se programa directamente sobre `main` ni `develop`.

Los mensajes usan Conventional Commits con SemVer: `feat:` para funcionalidad nueva, `fix:` para correcciones, `docs:`, `style:`, `refactor:`, `test:` y `chore:` para cambios que no alteran la versión pública, y `BREAKING CHANGE` para cambios incompatibles.

```mermaid
gitGraph
    commit id: "initial"
    branch develop
    checkout develop
    commit id: "integracion"
    branch feature/HU-XX
    checkout feature/HU-XX
    commit id: "feat(api): historia"
    checkout develop
    merge feature/HU-XX
    branch release/vX.Y.Z
    checkout release/vX.Y.Z
    commit id: "fix: estabilizacion"
    checkout main
    merge release/vX.Y.Z tag: "vX.Y.Z"
    checkout develop
    merge release/vX.Y.Z
```

## Documentación

- [`BACKLOG.md`](./BACKLOG.md): historias de usuario y backlog.
- [`docs/dod.md`](./docs/dod.md): Definition of Done.
- [`docs/requirements/`](./docs/requirements/): requisitos y backlog BDD.
- [`docs/diseno/`](./docs/diseno/): DER, esquema, arquitectura y diagramas UML.
- [`docs/architecture-decisions/`](./docs/architecture-decisions/): decisiones de arquitectura.
- [`docs/metrics/sprint-metrics-corte3.md`](./docs/metrics/sprint-metrics-corte3.md): métricas y evidencia disponible; los valores de GitHub Projects deben corresponder a exportes reales del tablero.

# ADR-002: autenticación stateless con JWT

- **Estado:** aceptada para la primera entrega funcional.
- **Fecha:** 2026-12-02.
- **Contexto:** las escrituras de cosechas y pedidos requieren identificar al usuario sin mantener sesiones del servidor.
- **Decisión:** verificar la contraseña BCrypt al iniciar sesión y emitir un JWT HS256 con el correo como subject, tipo de cuenta e ID de productor o comprador, con una duración de una hora. Spring Security valida los bearer tokens entrantes. El secreto de producción se inyecta como `JWT_SECRET`.
- **Consecuencias:** las consultas del catálogo, promedio, fletes y estado son públicas; registro y login también. Publicar exige un token de productor y crear/confirmar pedidos exige un token de comprador. El token no se guarda en el backend.

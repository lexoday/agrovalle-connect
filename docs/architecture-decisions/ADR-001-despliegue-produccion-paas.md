# ADR-001: despliegue de producción en Render

- **Estado:** propuesta implementada en infraestructura como código; despliegue remoto pendiente.
- **Fecha:** 2026-12-02.
- **Contexto:** el curso exige despliegue automático después de cambios en `main`, una base PostgreSQL administrada y una comprobación HTTP de salud.
- **Decisión:** empaquetar la aplicación con Docker y definir el servicio web en `render.yaml`. El workflow `CD Production` activa el deploy hook de Render y espera HTTP 200 en `/api/v1/estado`.
- **Consecuencias:** la aplicación inicia Flyway al arrancar, valida el esquema con Hibernate y solo informa `UP` cuando puede ejecutar `SELECT 1` en PostgreSQL. El equipo debe configurar `RENDER_DEPLOY_HOOK`, la variable `PRODUCTION_URL` y los secretos de la base de datos y JWT en el proveedor.
- **Evidencia que falta:** URL pública activa, valores de secretos configurados por el equipo, ejecución verde de CD y captura de respuesta real 200.

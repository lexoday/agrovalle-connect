# Métricas ágiles y calidad — Corte 3

## Fuente y límites de los datos

La información local permite verificar que Sprint 1 planificó 10 SP (HU-01: 5, HU-07: 2, HU-04: 3). El review técnico fechado el 29-10-2026 reportó históricamente 27 pruebas, 95,93% de instrucciones y 100% de ramas. Esas cifras corresponden a una revisión anterior a la autenticación JWT, pedidos, promedio de precios y migraciones nuevas; **no representan el estado actual**.

No hay en el checkout exportes de GitHub Projects ni fechas de entrada/salida por tarjeta. Por eso no se inventan valores de puntos terminados, WIP diario, Lead Time o Cycle Time. Para cerrar estas gráficas, exportar Insights del tablero real y registrar aquí el CSV/PNG y su periodo.

## Velocity por sprint

| Sprint | SP comprometidos con evidencia local | SP terminados con evidencia local | Fuente |
|---|---:|---:|---|
| Sprint 1 | 10 | Pendiente de validar en GitHub Projects | `docs/sprint-1-planning.md`; no se encontró review con DoD por HU |
| Sprint 2 | Pendiente de extraer | Pendiente de extraer | `docs/sprint-2-review.md` enumera alcance técnico, no puntos completados |
| Sprint 3 / Corte 3 | Pendiente de extraer | Pendiente de extraer | Requiere tablero Insights del equipo |

## Burndown y CFD

Las series diarias de trabajo restante y de tarjetas por estado no están en los archivos locales. Insertar exportes del tablero debajo y conservar las columnas Backlog, To Do, In Progress (WIP ≤ 3), Code Review (WIP ≤ 2) y Done. Sin snapshots históricos no se puede reconstruir un CFD real.

## Lead Time y Cycle Time

- **Lead Time:** fecha de Done menos fecha de creación de cada issue.
- **Cycle Time:** fecha de Done menos fecha de inicio de trabajo (entrada a In Progress).
- **Mediana y percentil 85:** pendiente de calcular sobre fechas exportadas del tablero. Excluir tarjetas canceladas y documentar el periodo observado.

## Cobertura JaCoCo

Ejecución local del 2026-12-02 con `mvn clean verify`: **89,26% de instrucciones** y **83,33% de ramas**, sobre 61 pruebas (0 fallidas). Checkstyle reportó 0 violaciones. El umbral Maven exige al menos 60% en ambos contadores. El HTML detallado queda en `target/site/jacoco/index.html` y no se versiona porque `target/` es salida generada.

## Evidencia por completar por el equipo

1. Adjuntar Velocity/Burnup y CFD exportados desde GitHub Projects.
2. Incluir las fechas de issues para calcular Lead y Cycle Time.
3. Adjuntar una captura del reporte JaCoCo y los resultados de CI una vez publicados en GitHub Actions.

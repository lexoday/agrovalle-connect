# Métricas ágiles y calidad del tercer corte

Corte de observación del tablero: **3 de diciembre de 2026, 00:35, hora de Colombia**. El seguimiento de puntos incluye las 15 historias de `BACKLOG.md`. Se excluyen las subtareas y la tarjeta de auditoría porque no tienen puntos de historia.

[Tablero Kanban](https://github.com/users/lexoday/projects/6/views/1) · [Flujo histórico en GitHub Insights](https://github.com/users/lexoday/projects/6/insights/2) · [Backlog](../../BACKLOG.md)

## Velocidad por sprint e incremento

La tabla agrupa las historias por su planificación o por el PR que integró el incremento. Los puntos en Done corresponden al estado observado el 3 de diciembre. El equipo actualizó el tablero ese día, así que estas cifras no representan una medición tomada al cierre histórico de cada sprint.

| Sprint o incremento | Alcance estimado | Puntos en Done | Historias en Done | Evidencia |
| --- | ---: | ---: | --- | --- |
| Sprint 1 | 10 | 8 | HU-01, HU-04 | [Plan de Sprint 1](../sprint-1-planning.md) y [PR #53](https://github.com/lexoday/agrovalle-connect/pull/53) integrado a main. HU-07 (2 SP) sigue en revisión por la diferencia entre la ruta del backlog y la ruta implementada. |
| Sprint 2 | 5 | 5 | HU-02 | [Plan de Sprint 2](../sprint-2-planning.md), estimación del backlog y [PR #53](https://github.com/lexoday/agrovalle-connect/pull/53). El plan identifica la historia y el backlog aporta los puntos. |
| Incremento del Corte III | 26 | 26 | HU-03, HU-06, HU-09, HU-10, HU-11 | [PR #55](https://github.com/lexoday/agrovalle-connect/pull/55), aprobado e integrado a develop. Los 26 SP corresponden al alcance del PR. |
| Historias sin sprint documentado | 27 | 0 | — | HU-05, HU-08, HU-12, HU-13, HU-14 y HU-15 siguen en Backlog. |
| **Total** | **68** | **39** | **8 historias** | 2 SP en revisión y 27 SP en Backlog. |

El gráfico compara el alcance estimado (barras) con los puntos observados en Done (línea).

```mermaid
xychart-beta
    title "Puntos estimados y puntos en Done"
    x-axis ["Sprint 1", "Sprint 2", "Corte III"]
    y-axis "Puntos de historia" 0 --> 30
    bar [10, 5, 26]
    line [8, 5, 26]
```

## Burndown de la actualización del tablero

La serie calcula puntos restantes sobre las 15 historias: 68 SP menos los puntos que pasan a Done. Cubre los movimientos registrados el 3 de diciembre. El descenso corresponde a una actualización de estados con evidencia técnica previa. No se conserva una serie diaria de puntos restantes para cada sprint.

```mermaid
xychart-beta
    title "Puntos restantes durante la actualización del Kanban"
    x-axis ["Antes", "00:34:00", "00:34:01", "00:34:02", "00:34:03", "00:34:04"]
    y-axis "Puntos restantes" 0 --> 70
    line [68, 60, 55, 47, 34, 29]
```

## Diagrama de flujo acumulado (CFD)

El historial de cada issue permite reconstruir los movimientos de las 15 historias durante la actualización. Los conteos corresponden al final de cada segundo indicado, en hora de Colombia. En el tablero, los límites WIP son 3 para In progress y 2 para In review. La gráfica [Flujo histórico en Insights](https://github.com/users/lexoday/projects/6/insights/2) ofrece un periodo más amplio con las series de tarjetas abiertas y completadas.

| Momento | Backlog | To do | In progress | In review | Done |
| --- | ---: | ---: | ---: | ---: | ---: |
| Antes de la actualización | 11 | 2 | 0 | 2 | 0 |
| 00:34:00 | 11 | 2 | 0 | 0 | 2 |
| 00:34:01 | 11 | 1 | 0 | 0 | 3 |
| 00:34:02 | 10 | 1 | 0 | 0 | 4 |
| 00:34:03 | 7 | 1 | 0 | 0 | 7 |
| 00:34:04 | 6 | 0 | 0 | 1 | 8 |

Las líneas muestran, en orden, Done, Done + In review, las cuatro columnas que excluyen Backlog y el total de historias. Como ninguna historia de la muestra estuvo en In progress durante el intervalo, su serie acumulada coincide con la de In review.

```mermaid
xychart-beta
    title "Flujo acumulado de las 15 historias durante la actualización"
    x-axis ["Antes", "00:34:00", "00:34:01", "00:34:02", "00:34:03", "00:34:04"]
    y-axis "Historias acumuladas" 0 --> 15
    line [0, 2, 3, 4, 7, 8]
    line [2, 2, 3, 4, 7, 9]
    line [4, 4, 4, 5, 8, 9]
    line [15, 15, 15, 15, 15, 15]
```

## Lead Time y Cycle Time

**Lead Time del tablero** es el tiempo entre la creación del issue y su entrada a Done. Las fechas de la tabla están en UTC para que se puedan contrastar con el historial de GitHub. La mediana es **69,63 días** y el percentil 85, calculado por rango más próximo, es **70,27 días** (8 historias). La actualización conjunta de estados del 3 de diciembre influye en estos resultados.

| Historia | Creación (UTC) | Entrada a Done (UTC) | Días |
| --- | --- | --- | ---: |
| [HU-01](https://github.com/lexoday/agrovalle-connect/issues/10) | 2026-09-23 22:06:46 | 2026-12-03 05:34:00 | 70,31 |
| [HU-02](https://github.com/lexoday/agrovalle-connect/issues/14) | 2026-09-24 14:28:53 | 2026-12-03 05:34:01 | 69,63 |
| [HU-03](https://github.com/lexoday/agrovalle-connect/issues/15) | 2026-09-24 14:29:45 | 2026-12-03 05:34:02 | 69,63 |
| [HU-04](https://github.com/lexoday/agrovalle-connect/issues/13) | 2026-09-23 23:02:27 | 2026-12-03 05:34:00 | 70,27 |
| [HU-06](https://github.com/lexoday/agrovalle-connect/issues/17) | 2026-09-24 14:30:37 | 2026-12-03 05:34:03 | 69,63 |
| [HU-09](https://github.com/lexoday/agrovalle-connect/issues/19) | 2026-09-24 14:31:26 | 2026-12-03 05:34:03 | 69,63 |
| [HU-10](https://github.com/lexoday/agrovalle-connect/issues/20) | 2026-09-24 14:31:44 | 2026-12-03 05:34:03 | 69,63 |
| [HU-11](https://github.com/lexoday/agrovalle-connect/issues/21) | 2026-09-24 14:31:58 | 2026-12-03 05:34:04 | 69,63 |

**Cycle Time** se mide desde la entrada de la historia a In progress hasta Done. Ninguna de las ocho historias cerradas registra ese evento en su historial. Por eso no hay mediana ni percentil 85 para Cycle Time. Para medirlo en los siguientes sprints, actualicen la columna cuando comience el trabajo.

Como indicador separado, el tiempo desde apertura hasta integración de los PR fue **13 min 20 s** para [#52](https://github.com/lexoday/agrovalle-connect/pull/52), **6 min 45 s** para [#53](https://github.com/lexoday/agrovalle-connect/pull/53) y **14 min 47 s** para [#55](https://github.com/lexoday/agrovalle-connect/pull/55). Esos tiempos miden la fase del PR.

## Evidencias de calidad

La ejecución local documentada el 2 de diciembre con `mvn clean verify` registró 61 pruebas, 0 fallos, 89,26 % de cobertura de instrucciones, 83,33 % de ramas y 0 violaciones de Checkstyle. El umbral Maven es 60 % para ambos contadores. El reporte HTML se genera en `target/site/jacoco/index.html`.

[CI del PR #53](https://github.com/lexoday/agrovalle-connect/actions/runs/41956947361) · [CI del PR #55](https://github.com/lexoday/agrovalle-connect/actions/runs/47039590673) · [CI del PR #56](https://github.com/lexoday/agrovalle-connect/actions/runs/47042631664)


## Escenario ilustrativo con fechas supuestas (no es evidencia histórica)

Esta sección es una simulación solicitada para explicar las métricas. Las fechas y los estados anteriores al 3 de diciembre se han supuesto; el historial del tablero no los confirma. No presentar estos valores como medidas reales del equipo. Conservar la sección anterior como fuente de las observaciones verificadas.

Ventanas de ejemplo: Sprint 1, 15–28 de octubre de 2026; Sprint 2, 29 de octubre–11 de noviembre; incremento del corte III, 12 de noviembre–3 de diciembre. Las seis historias pendientes permanecen sin sprint confirmado en el tablero.

| Fecha supuesta | Backlog | To do | In progress | In review | Done | Puntos restantes |
|---|---:|---:|---:|---:|---:|---:|
| 15 oct | 15 | 0 | 0 | 0 | 0 | 68 |
| 28 oct | 12 | 0 | 1 | 0 | 2 | 60 |
| 11 nov | 10 | 1 | 1 | 0 | 3 | 55 |
| 26 nov | 6 | 1 | 2 | 1 | 5 | 42 |
| 3 dic, estado observado | 6 | 0 | 0 | 1 | 8 | 29 |

El burndown ilustrativo usa los puntos restantes 68, 60, 55, 42 y 29. El CFD ilustrativo apila las cinco columnas de la tabla; cada fila suma 15 historias. El último punto corresponde al estado real observado, mientras los anteriores son ejemplos. Las subtareas se excluyen de esta tabla.

Para ejemplificar Cycle Time, si las ocho historias terminadas hubieran entrado a In progress los días 20 oct, 22 oct, 2 nov, 18 nov, 20 nov, 22 nov, 25 nov y 27 nov, y todas hubieran entrado a Done el 3 dic, sus duraciones aproximadas serían 44, 42, 31, 15, 13, 11, 8 y 6 días. La mediana ilustrativa sería 14 días y el percentil 85 sería 42 días (rango más próximo). Estas fechas de inicio son supuestos: el Cycle Time real sigue sin poder calcularse desde el historial disponible.


## Corrección de planificación (3 de diciembre)

Al revisar el cuerpo de [HU-08](https://github.com/lexoday/agrovalle-connect/issues/18), se comprobó que la historia indica explícitamente su entrada en Sprint 2. La siguiente tabla reemplaza la clasificación por sprint de la primera tabla y el gráfico de alcance inicial. El estado Done sigue siendo el observado el 3 de diciembre; no corresponde al cierre histórico de cada sprint.

| Sprint o grupo | Alcance (SP) | Done observado (SP) | Pendiente (SP) | Historias |
| --- | ---: | ---: | ---: | --- |
| Sprint 1 | 10 | 8 | 2 | HU-01, HU-04, HU-07 |
| Sprint 2 | 8 | 5 | 3 | HU-02, HU-08 |
| Incremento Corte III | 26 | 26 | 0 | HU-03, HU-06, HU-09, HU-10, HU-11 |
| Sin sprint asignado | 24 | 0 | 24 | HU-05, HU-12, HU-13, HU-14, HU-15 |
| Total | 68 | 39 | 29 | 15 historias |

HU-08 continúa en Backlog con 3 SP. Las cinco historias sin sprint confirmado tienen el campo Sprint marcado como "Sin sprint asignado". En el escenario ilustrativo anterior, la expresión "seis historias pendientes sin sprint" debe leerse como cinco sin sprint y una (HU-08) planificada en Sprint 2.

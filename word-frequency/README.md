# 🧩 Backend Interview Training · Soluciones

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)
![Nivel](https://img.shields.io/badge/Nivel-Senior%20%2F%20Staff-blueviolet)
![Estado](https://img.shields.io/badge/Estado-en%20progreso-yellow)

Mis soluciones **hechas a mano** a los ejercicios de entrenamiento para entrevistas de backend Senior / Staff.

> 📚 Los enunciados, el plan de estudio, las preguntas del entrevistador y las referencias viven en el repo hermano:
> **[droidsam1/backend-interview-training](https://github.com/droidsam1/backend-interview-training)**
>
> Este repo contiene únicamente **mis soluciones**, un proyecto por ejercicio.

---

## 🎯 Objetivo

Practicar problemas típicos de entrevistas de backend (estructuras de datos, concurrencia, resiliencia, diseño de APIs) escribiendo la solución por mi cuenta, y dejar constancia del resultado para poder revisarlo más adelante.

## 🗺️ Cómo se relacionan los dos repos

| Repo | Contenido |
|------|-----------|
| [backend-interview-training](https://github.com/droidsam1/backend-interview-training) | Enunciados, esqueletos con TODO, tests de contrato, plan, temario, rúbrica y diseño de sistemas |
| **backend-interview-training-solutions** (este) | Mis soluciones, un proyecto independiente por ejercicio |

Flujo de trabajo:

1. Leo el enunciado en [`exercises/`](https://github.com/droidsam1/backend-interview-training/tree/main/exercises) del repo de entrenamiento.
2. Intento resolverlo sin mirar soluciones (sin IA los primeros 40 minutos).
3. Guardo mi solución aquí, en su propia carpeta.
4. Reviso con [`interviewer/`](https://github.com/droidsam1/backend-interview-training/tree/main/interviewer) y [`references/`](https://github.com/droidsam1/backend-interview-training/tree/main/references), y anoto el resultado en `PROGRESS.md` del repo de entrenamiento.

## 📦 Soluciones

| Ejercicio | Carpeta | Estado |
|-----------|---------|:------:|
| Word Frequency | [`word-frequency/`](./word-frequency) | ✅ |
| Merge Intervals | `merge-intervals/` | ⬜ |
| TTL Cache | `ttl-cache/` | ⬜ |
| Rate Limiter | `rate-limiter/` | ⬜ |
| Retry | `retry/` | ⬜ |
| Circuit Breaker | `circuit-breaker/` | ⬜ |
| Token Manager | `token-manager/` | ⬜ |
| Bank Account | `bank-account/` | ⬜ |
| Concurrent Wallet | `concurrent-wallet/` | ⬜ |
| Currency Converter | `currency-converter/` | ⬜ |
| Payment Service | `payment-service/` | ⬜ |

✅ resuelto · ⬜ pendiente

> La lista sigue los ejercicios del repo de entrenamiento; iré actualizando la tabla a medida que añada proyectos.

## 🚀 Ejecutar un proyecto

Requisitos: **JDK 21** y **Maven**.

```bash
java -version      # debe indicar 21
mvn -version

cd word-frequency
mvn test
```

Cada carpeta es un proyecto independiente con su propio `pom.xml`.

## 🗂️ Estructura

```
backend-interview-training-solutions/
├── README.md
├── word-frequency/        # un proyecto Maven por ejercicio
│   ├── pom.xml
│   └── src/
└── ...
```

## ⚠️ Notas

- Son **mis** soluciones: no son la única forma ni necesariamente la óptima. Si estás practicando, intenta el ejercicio antes de mirarlas.
- Material original de práctica; no contiene pruebas oficiales ni código, datos o documentos de ningún empleador.
- Java 21 es una elección de entrenamiento; confirma siempre el lenguaje y la versión con cada recruiter.

## 🔗 Enlaces

- 🏋️ Repo de entrenamiento: <https://github.com/droidsam1/backend-interview-training>
- 📋 Plan: [PLAN.md](https://github.com/droidsam1/backend-interview-training/blob/main/PLAN.md) · Progreso: [PROGRESS.md](https://github.com/droidsam1/backend-interview-training/blob/main/PROGRESS.md) · Temario: [TOPICS.md](https://github.com/droidsam1/backend-interview-training/blob/main/TOPICS.md)

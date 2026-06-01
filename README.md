# Pedidos Refactoring U11 Post 2

[![CI](https://github.com/LindaBohorquez/bohorquez-post2-u11/actions/workflows/ci.yml/badge.svg)](https://github.com/LindaBohorquez/bohorquez-post2-u11/actions/workflows/ci.yml)

Proyecto de la segunda parte de U11. La entrega parte del Post 1 y agrega dos
refactors sobre condicionales complejos: Strategy para el calculo de envios y
guard clauses para la aprobacion de credito.

## SonarQube

Project key:

```text
refactoring-u11-post2
```

Comando usado:

```bash
./mvnw clean verify sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.projectKey=refactoring-u11-post2
```

![Quality Gate Passed](docs/sonar-dashboard-after.png)

## Comparativo

| Metrica | Antes del refactor | Despues del refactor |
| --- | ---: | ---: |
| Quality Gate | Con issues nuevos | Passed |
| Code smells | 4 | 0 |
| Bugs | 0 | 0 |
| Vulnerabilities | 0 | 0 |
| Coverage | 88.7% | 89.0% |
| Duplicated lines | 0.0% | 0.0% |
| Technical debt | 20 min | 0 min |
| Cognitive complexity del proyecto | 39 | 27 |

| Metodo / archivo | Antes | Despues |
| --- | ---: | ---: |
| `EnvioService.calcularEnvio` | switch con 5 casos; archivo `EnvioService` complexity 6 | delega a `EstrategiaEnvio`; archivo `EnvioService` complexity 3 |
| `CreditoService.aprobarCredito` | anidamiento tipo flecha; cognitive complexity 15 | 5 guard clauses + retorno final; cognitive complexity 5 |

La complejidad ciclomatica total del proyecto sube de 97 a 103 porque Strategy
crea clases y metodos nuevos. Aun asi, la complejidad cognitiva baja de 39 a 27
y los code smells quedan en 0, que era el objetivo principal del refactor.

## Refactors aplicados

- `calcularEnvio` se reemplazo por polimorfismo con la interfaz
  `EstrategiaEnvio`.
- `EnvioService` recibe `Map<String, EstrategiaEnvio>` por constructor y arma el
  mapa de estrategias por tipo de envio.
- Se agregaron estrategias para `ESTANDAR`, `EXPRESS`, `MISMO_DIA` y `GRATIS`.
- `aprobarCredito` quedo con exactamente seis lineas de decision: cinco guard
  clauses y un retorno de aprobacion.
- Las pruebas base de envio y credito se escribieron antes del refactor y no se
  cambiaron despues.

## Reflexion Open/Closed

Con Strategy, `EnvioService` queda cerrado a modificaciones cuando aparece un
nuevo tipo de envio. Para extender el sistema solo se agrega otra clase que
implemente `EstrategiaEnvio`, sin tocar la logica central. Esto reduce el riesgo
de romper casos existentes y hace que las pruebas se enfoquen en cada
comportamiento nuevo.

## Validacion

```text
Tests run: 29, Failures: 0, Errors: 0, Skipped: 0
Quality Gate: Passed
Code smells: 0
Coverage: 89.0%
```

## Commits principales

```text
9326793 Agrega pruebas base para envio y credito
6c5062c Refactoriza envio con Strategy
776f66b Refactoriza credito con guard clauses
8d93594 Ajusta refactor para pasar Quality Gate
```

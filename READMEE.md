# Proyecto PFase1 - Satélite de Biorremediación

## Desarrolladores
- Angelina Jimenez Morales 
- Jose Carlos Pacheco

## Descripción del proyecto
Sistema que procesa telemetría satelital  usando una Pila, y simula el despliegue de nutrientes (Vitamina P / Vitamina I)
sobre un conjunto de parcelas mediante una Cola y una Bolsa.

## Estructura de ramas (branches)
- Fase_1: contiene el algoritmo base de decodificación de telemetría
  mediante Pila (operadores +, -, *, /, y comandos ABS, POP, DUP, SWAP).
- Fase_2: contiene la simulación completa del Satélite (Cola de Parcelas,
  Bolsa de vitaminas, lógica de Triage y pruebas unitarias con JUnit).

## Cómo ejecutar
1. Clonar el repositorio y abrir en IntelliJ IDEA.
2. Cambiar a la rama que se desee evaluar (Fase_1 o Fase_2).


## Observaciones importantes
- En la Fase 2, la telemetría y las coordenadas de las 30 parcelas se generan
  de forma aleatoria en cada ejecución, por lo que los resultados (cuántas
  parcelas quedan NUTRIDAS, MUERTAS POR TOXICIDAD, MUERTAS POR ESCASEZ o
  DESCARTADAS) pueden variar entre corridas. Esto es un comportamiento
  esperado del sistema, no un error.
- Las pruebas unitarias (paquete `test`, clase `Fase2Test`) sí usan datos fijos
  (no aleatorios) para que sean repetibles y verificables.
- Para correr las pruebas unitarias se requiere tener JUnit4 agregado al
  classpath del proyecto en IntelliJ.

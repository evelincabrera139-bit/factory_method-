# Especificación del caso de uso — Cafetería The Bear · Factory Method

> **Entregable del agente:** Analista de dominio · **Entrada del flujo agéntico**
> Este documento es lo primero que se escribe; todos los demás agentes trabajan a partir de él.

## 1. Contexto del negocio

**Cafetería The Bear** es una cafetería de especialidad con barra de café, cocina de sándwiches
y panadería propia. Atiende clientes que comen **en mesa** o piden **para llevar**.
El sistema modela la operación diaria para poner en práctica el patrón de diseño creacional **Factory Method**.

### Actores

| Actor | Descripción |
|-------|-------------|
| Barista | Prepara bebidas en la barra y usa la máquina de espresso. |

## 2. Caso de uso

### CU-02 · Atender pedidos de bebidas por estación — **Factory Method**
- **Problema:** el proceso de atender es igual en todas las estaciones, pero cada una prepara una bebida distinta.
- **Flujo principal:** el pedido llega a una estación (`EstacionCafeCaliente`, `EstacionBarFrio`, `EstacionTe`);
  la estación crea la bebida con su método fábrica, verifica la receta y la registra.
- **Reglas:** precio = precio base × factor del tamaño (CHICO 1.00, MEDIANO 1.20, GRANDE 1.40).
- **Criterio de aceptación:** se puede agregar una estación nueva sin modificar `EstacionBebidas`.

## 3. Requisitos no funcionales

1. Java 17 o superior, sin dependencias de producción (solo JUnit 4 para pruebas).
2. Todos los identificadores, textos y comentarios **en español**.
3. Cada clase, método y atributo con comentario Javadoc (verificado con `-Xdoclint:all`).
4. Compilación sin advertencias (`-Xlint:all -Werror`).
5. Montos con `BigDecimal` (nunca `double`).

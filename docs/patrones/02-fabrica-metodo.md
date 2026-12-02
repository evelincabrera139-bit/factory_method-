# Factory Method (Método fábrica)

> Patrón creacional · Caso de uso: **CU-02 Atender pedidos de bebidas por estación** · Paquete: `com.thebear.cafeteria.fabricametodo`

![Cada estación de la barra produce su propia bebida.](../infografias/fotos/fabrica-metodo-cappuccino.jpg)
*Cada estación de la barra produce su propia bebida. Foto: Frettie (CC BY 3.0), ver [créditos](../infografias/fotos/CREDITOS.md).*

📊 **Infografía (imagen):** [`../infografias/02-fabrica-metodo.png`](../infografias/02-fabrica-metodo.png)

## 1. Definición conceptual

Define una **interfaz para crear un objeto**, pero deja que **las subclases decidan qué clase instanciar**. Permite que una clase delegue la creación en sus subclases.

## 2. Problema en la Cafetería The Bear

La barra se divide en estaciones (café caliente, bar frío y té). El proceso de **atender** un pedido es idéntico —crear, verificar la receta, registrar—, pero cada estación prepara una bebida distinta. Un `if/switch` por tipo de bebida crecería con cada estación nueva.

## 3. Solución aplicada

`EstacionBebidas` (creador abstracto) implementa `atenderPedido()` y declara el método fábrica abstracto `crearBebida(Tamanio)`. Cada estación concreta lo sobrescribe y devuelve su producto: `Cappuccino`, `ColdBrew` o `TeChaiLatte`.

## 4. Participantes

| Rol en el patrón | Clase(s) | Responsabilidad |
|---|---|---|
| Producto | `Bebida` / `BebidaBase` | Interfaz común de lo que se crea. |
| Producto concreto | `Cappuccino`, `ColdBrew`, `TeChaiLatte` | Bebidas reales. |
| Creador | `EstacionBebidas` | Declara `crearBebida()` y lo usa en `atenderPedido()`. |
| Creador concreto | `EstacionCafeCaliente`, `EstacionBarFrio`, `EstacionTe` | Deciden qué bebida crear. |

## 5. Diagrama de clases UML

![Diagrama UML de Factory Method](../uml/imagenes/02-fabrica-metodo.svg)

Fuente editable: [`docs/uml/fuentes/02-fabrica-metodo.dot`](../uml/fuentes/02-fabrica-metodo.dot)

## 6. Fragmento clave del código

```java
public Bebida atenderPedido(Tamanio tamanio) {
    Objects.requireNonNull(tamanio, "Se debe indicar el tamaño");
    Bebida bebida = crearBebida(tamanio);   // <- aquí actúa el Factory Method
    if (bebida.obtenerPasosPreparacion().isEmpty()) {
        throw new IllegalStateException("La bebida no tiene receta");
    }
    bebidasEntregadas.add(bebida);
    return bebida;
}

// En EstacionBarFrio:
@Override
protected Bebida crearBebida(Tamanio tamanio) {
    return new ColdBrew(tamanio);
}
```

## 7. Ventajas

- Principio abierto/cerrado: una estación de matcha es solo una subclase nueva (hay una prueba que lo demuestra).
- El algoritmo común (`atenderPedido`) no conoce las clases concretas.
- Bajo acoplamiento entre quien usa y quien crea.

## 8. Desventajas

- Una jerarquía de creadores paralela a la de productos (más clases).
- Para variaciones simples puede ser excesivo frente a una fábrica parametrizada.

## 9. ¿Cuándo usarlo?

Cuando una clase no puede anticipar qué objetos debe crear, o cuando quieres que las subclases especifiquen los productos manteniendo un proceso común.

## 10. Cómo comprobarlo

```bash
./scripts/compilar.sh && ./scripts/ejecutar.sh
```

Pruebas: [`src/test/java/com/thebear/cafeteria/fabricametodo/EstacionBebidasTest.java`](../../src/test/java/com/thebear/cafeteria/fabricametodo/EstacionBebidasTest.java)

## 11. Infografía

![Infografía de 02-fabrica-metodo](../infografias/02-fabrica-metodo.png)

---
[← Volver al README](../../README.md)

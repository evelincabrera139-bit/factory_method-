# Diagramas UML · Patrón Factory Method

Todos los diagramas se generan a partir de fuentes de texto (versionables) con:

```bash
./scripts/generar-diagramas.sh     # requiere Graphviz (dot) y Python 3
```

| Diagrama | Tipo UML | Imagen | Fuente |
|----------|----------|--------|--------|
| Paquetes del proyecto | Paquetes | [SVG](imagenes/00-paquetes.svg) · [PNG](imagenes/00-paquetes.png) | [`00-paquetes.dot`](fuentes/00-paquetes.dot) |
| Factory Method | Clases | [SVG](imagenes/02-fabrica-metodo.svg) · [PNG](imagenes/02-fabrica-metodo.png) | [`02-fabrica-metodo.dot`](fuentes/02-fabrica-metodo.dot) |
| CU-02 Atender pedidos de bebidas por estación | Casos de uso | [SVG](imagenes/06-casos-de-uso.svg) · [PNG](imagenes/06-casos-de-uso.png) | [`06-casos-de-uso.dot`](fuentes/06-casos-de-uso.dot) |
| CU-02 Atender pedidos de bebidas por estación | Secuencia | [SVG](imagenes/07-secuencia-cu-02.svg) · [PNG](imagenes/07-secuencia-cu-02.png) | [`07-secuencia-cu-02.py`](fuentes/07-secuencia-cu-02.py) |

## Notación usada

| Elemento | Significado |
|----------|-------------|
| Encabezado `«Rol»` | Rol que cumple la clase dentro del patrón |
| Nombre en *cursiva* | Clase abstracta o interfaz |
| Línea continua + triángulo hueco | Herencia (`extends`) |
| Línea punteada + triángulo hueco | Realización (`implements`) |
| Línea punteada + flecha abierta | Dependencia (usa / «crea») |
| Rombo relleno / hueco | Composición / agregación |
| `+` `-` `#` `~` | público, privado, protegido, de paquete |

## Diagrama de clases

![Clases Factory Method](imagenes/02-fabrica-metodo.png)

## Paquetes y casos de uso

![Paquetes](imagenes/00-paquetes.png)

![Casos de uso](imagenes/06-casos-de-uso.png)

## Secuencia del caso de uso

![Secuencia](imagenes/07-secuencia-cu-02.png)

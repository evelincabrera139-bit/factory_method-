# Infografía del patrón Factory Method (formato imagen)

La infografía es una **imagen PNG** (1200 px de ancho) con la **definición conceptual** del patrón, la
analogía en la cafetería, **fotografías reales** relacionadas con el tema, problema y solución,
participantes, diagrama UML, ventajas, desventajas, el código clave y cuándo usarlo.

![Infografía Factory Method](02-fabrica-metodo.png)

## Cómo se genera

```bash
python3 docs/infografias/fuentes/generar_infografias.py
```

- `fuentes/contenido.json`: textos del patrón y créditos de las fotos.
- `fuentes/generar_infografias.py`: arma el póster HTML y lo captura como PNG con Chrome sin interfaz.
- `fotos/`: fotografías reales usadas, con sus créditos en [`fotos/CREDITOS.md`](fotos/CREDITOS.md).

Requisitos para regenerarla: Python 3 con Pillow y Google Chrome o Chromium. No se necesita internet.

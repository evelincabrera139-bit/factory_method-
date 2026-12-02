#!/usr/bin/env bash
# ---------------------------------------------------------------------------
# generar-diagramas.sh — Renderiza los diagramas UML (.dot) a SVG y PNG.
# Requiere Graphviz (comando "dot").
# Uso:  ./scripts/generar-diagramas.sh
# ---------------------------------------------------------------------------
set -euo pipefail
source "$(dirname "$0")/comun.sh"

FUENTES_UML="$RAIZ/docs/uml/fuentes"
IMAGENES_UML="$RAIZ/docs/uml/imagenes"
mkdir -p "$IMAGENES_UML"

if ! command -v dot >/dev/null 2>&1; then
  echo "Graphviz no está instalado; se conservan las imágenes ya generadas."
  exit 0
fi

titulo "Generando diagramas UML"
for fuente in "$FUENTES_UML"/*.dot; do
  nombre="$(basename "$fuente" .dot)"
  dot -Tsvg "$fuente" -o "$IMAGENES_UML/$nombre.svg"
  dot -Tpng -Gdpi=110 "$fuente" -o "$IMAGENES_UML/$nombre.png"
  echo "  ✔ $nombre (svg + png)"
done

# Diagrama de secuencia (generado con Python, ver su fuente para detalles).
if command -v python3 >/dev/null 2>&1; then
  for guion in "$FUENTES_UML"/*.py; do
    nombre="$(basename "$guion" .py)"
    python3 "$guion" "$IMAGENES_UML"
    if command -v rsvg-convert >/dev/null 2>&1; then
      rsvg-convert "$IMAGENES_UML/$nombre.svg" -o "$IMAGENES_UML/$nombre.png"
      echo "  ✔ $nombre (png)"
    fi
  done
fi

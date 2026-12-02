package com.thebear.cafeteria.fabricametodo;

import java.math.BigDecimal;

/**
 * Tamaños disponibles para las bebidas de la cafetería.
 *
 * <p>Cada tamaño tiene una capacidad en mililitros y un factor que
 * multiplica el precio base de la bebida.</p>
 */
public enum Tamanio {

    /** Vaso o taza de 240 ml; precio base. */
    CHICO(240, "1.00"),

    /** Vaso o taza de 355 ml; 20 % más caro. */
    MEDIANO(355, "1.20"),

    /** Vaso o taza de 473 ml; 40 % más caro. */
    GRANDE(473, "1.40");

    /** Capacidad del recipiente en mililitros. */
    private final int mililitros;

    /** Factor por el que se multiplica el precio base. */
    private final BigDecimal factorPrecio;

    /**
     * Constructor del enum.
     *
     * @param mililitros   capacidad del recipiente
     * @param factorPrecio factor de precio, como texto para precisión exacta
     */
    Tamanio(int mililitros, String factorPrecio) {
        this.mililitros = mililitros;
        this.factorPrecio = new BigDecimal(factorPrecio);
    }

    /**
     * Devuelve la capacidad del tamaño.
     *
     * @return mililitros
     */
    public int obtenerMililitros() {
        return mililitros;
    }

    /**
     * Devuelve el factor de precio del tamaño.
     *
     * @return factor multiplicador
     */
    public BigDecimal obtenerFactorPrecio() {
        return factorPrecio;
    }
}

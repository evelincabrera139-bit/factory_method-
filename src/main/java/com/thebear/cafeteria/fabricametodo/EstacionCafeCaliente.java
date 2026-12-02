package com.thebear.cafeteria.fabricametodo;

/**
 * <b>Creador concreto</b>: estación de café caliente.
 *
 * <p>Su método fábrica produce un {@link Cappuccino}.</p>
 */
public class EstacionCafeCaliente extends EstacionBebidas {

    /**
     * Crea una instancia de {@code EstacionCafeCaliente}.
     */
    public EstacionCafeCaliente() {
        // Sin estado inicial que configurar.
    }

    /** {@inheritDoc} */
    @Override
    protected Bebida crearBebida(Tamanio tamanio) {
        return new Cappuccino(tamanio);
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerNombreEstacion() {
        return "Estación de café caliente";
    }
}

package com.thebear.cafeteria.fabricametodo;

/**
 * <b>Creador concreto</b>: estación de tés e infusiones.
 *
 * <p>Su método fábrica produce un {@link TeChaiLatte}.</p>
 */
public class EstacionTe extends EstacionBebidas {

    /**
     * Crea una instancia de {@code EstacionTe}.
     */
    public EstacionTe() {
        // Sin estado inicial que configurar.
    }

    /** {@inheritDoc} */
    @Override
    protected Bebida crearBebida(Tamanio tamanio) {
        return new TeChaiLatte(tamanio);
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerNombreEstacion() {
        return "Estación de té";
    }
}

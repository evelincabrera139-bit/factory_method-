package com.thebear.cafeteria.fabricametodo;

/**
 * <b>Creador concreto</b>: bar de bebidas frías.
 *
 * <p>Su método fábrica produce un {@link ColdBrew}.</p>
 */
public class EstacionBarFrio extends EstacionBebidas {

    /**
     * Crea una instancia de {@code EstacionBarFrio}.
     */
    public EstacionBarFrio() {
        // Sin estado inicial que configurar.
    }

    /** {@inheritDoc} */
    @Override
    protected Bebida crearBebida(Tamanio tamanio) {
        return new ColdBrew(tamanio);
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerNombreEstacion() {
        return "Bar frío";
    }
}

package com.thebear.cafeteria.fabricametodo;

import com.thebear.cafeteria.util.Moneda;

import java.util.List;

/**
 * <b>Producto concreto</b>: chai latte con especias.
 *
 * <p>Lo fabrica la {@link EstacionTe}.</p>
 */
public class TeChaiLatte extends BebidaBase {

    /** Precio del chai latte en tamaño chico. */
    public static final String PRECIO_BASE = "58.00";

    /**
     * Crea un chai latte del tamaño indicado.
     *
     * @param tamanio tamaño solicitado
     */
    public TeChaiLatte(Tamanio tamanio) {
        super("Chai Latte", Moneda.de(PRECIO_BASE), tamanio);
    }

    /** {@inheritDoc} */
    @Override
    public boolean esCaliente() {
        return true;
    }

    /** {@inheritDoc} */
    @Override
    public List<String> obtenerPasosPreparacion() {
        return List.of(
                "Infusionar té negro con canela, cardamomo y jengibre",
                "Endulzar con miel de agave",
                "Agregar leche vaporizada");
    }
}

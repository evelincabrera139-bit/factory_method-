package com.thebear.cafeteria.fabricametodo;

import com.thebear.cafeteria.util.Moneda;

import java.util.List;

/**
 * <b>Producto concreto</b>: café de extracción en frío (cold brew).
 *
 * <p>Lo fabrica la {@link EstacionBarFrio}.</p>
 */
public class ColdBrew extends BebidaBase {

    /** Precio del cold brew en tamaño chico. */
    public static final String PRECIO_BASE = "60.00";

    /**
     * Crea un cold brew del tamaño indicado.
     *
     * @param tamanio tamaño solicitado
     */
    public ColdBrew(Tamanio tamanio) {
        super("Cold Brew", Moneda.de(PRECIO_BASE), tamanio);
    }

    /** {@inheritDoc} */
    @Override
    public boolean esCaliente() {
        return false;
    }

    /** {@inheritDoc} */
    @Override
    public List<String> obtenerPasosPreparacion() {
        return List.of(
                "Tomar concentrado reposado 18 horas en frío",
                "Llenar el vaso con hielo",
                "Servir concentrado y completar con agua filtrada");
    }
}

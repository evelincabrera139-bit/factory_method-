package com.thebear.cafeteria.fabricametodo;

import com.thebear.cafeteria.util.Moneda;

import java.util.List;

/**
 * <b>Producto concreto</b>: cappuccino caliente de la casa.
 *
 * <p>Lo fabrica la {@link EstacionCafeCaliente}.</p>
 */
public class Cappuccino extends BebidaBase {

    /** Precio del cappuccino en tamaño chico. */
    public static final String PRECIO_BASE = "55.00";

    /**
     * Crea un cappuccino del tamaño indicado.
     *
     * @param tamanio tamaño solicitado
     */
    public Cappuccino(Tamanio tamanio) {
        super("Cappuccino", Moneda.de(PRECIO_BASE), tamanio);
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
                "Moler 18 g de café de especialidad",
                "Extraer doble shot de espresso",
                "Texturizar leche entera a 65 °C",
                "Verter la leche formando arte latte");
    }
}

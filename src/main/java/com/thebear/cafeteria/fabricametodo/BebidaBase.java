package com.thebear.cafeteria.fabricametodo;

import com.thebear.cafeteria.util.Moneda;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Objects;

/**
 * Clase base abstracta con el comportamiento común de todas las bebidas.
 *
 * <p>Evita repetir en cada bebida concreta el cálculo del precio según el
 * tamaño y el manejo de los atributos básicos.</p>
 */
public abstract class BebidaBase implements Bebida {

    /** Nombre comercial de la bebida. */
    private final String nombre;

    /** Precio de la bebida en tamaño chico. */
    private final BigDecimal precioBase;

    /** Tamaño elegido por el cliente. */
    private final Tamanio tamanio;

    /**
     * Constructor protegido: solo lo usan las subclases.
     *
     * @param nombre     nombre comercial
     * @param precioBase precio en tamaño chico
     * @param tamanio    tamaño elegido
     */
    protected BebidaBase(String nombre, BigDecimal precioBase, Tamanio tamanio) {
        this.nombre = Objects.requireNonNull(nombre, "La bebida necesita nombre");
        this.precioBase = Objects.requireNonNull(precioBase, "La bebida necesita precio");
        this.tamanio = Objects.requireNonNull(tamanio, "La bebida necesita tamaño");
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerNombre() {
        return nombre;
    }

    /** {@inheritDoc} */
    @Override
    public Tamanio obtenerTamanio() {
        return tamanio;
    }

    /**
     * {@inheritDoc}
     *
     * <p>Se calcula como {@code precioBase × factorDelTamaño}.</p>
     */
    @Override
    public BigDecimal obtenerPrecio() {
        return Moneda.redondear(precioBase.multiply(tamanio.obtenerFactorPrecio()));
    }

    /**
     * Representación legible, útil para la bitácora y el ticket.
     *
     * @return texto como "Cappuccino MEDIANO (355 ml) - $66.00 MXN"
     */
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%s %s (%d ml) - %s", nombre, tamanio,
                tamanio.obtenerMililitros(), Moneda.formatear(obtenerPrecio()));
    }
}

package com.thebear.cafeteria.fabricametodo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * <h2>Patrón Factory Method — Estaciones de bebidas</h2>
 *
 * <p><b>Creador abstracto.</b> En la Cafetería The Bear la barra se divide
 * en estaciones (café caliente, bar frío y té). El proceso para
 * <i>atender</i> un pedido es siempre el mismo —crear la bebida, seguir
 * sus pasos y registrarla—, pero <b>qué bebida se crea</b> lo decide cada
 * estación concreta al implementar el método fábrica
 * {@link #crearBebida(Tamanio)}.</p>
 *
 * <p>Ventaja: si mañana se agrega una estación de matcha, basta con crear
 * una subclase nueva; este código no cambia (principio abierto/cerrado).</p>
 */
public abstract class EstacionBebidas {

    /**
     * Crea una instancia de {@code EstacionBebidas}.
     */
    protected EstacionBebidas() {
        // Sin estado inicial que configurar.
    }

    /** Bebidas entregadas por esta estación durante el turno. */
    private final List<Bebida> bebidasEntregadas = new ArrayList<>();

    /**
     * <b>Método fábrica.</b> Cada subclase decide qué bebida concreta crear.
     *
     * @param tamanio tamaño solicitado por el cliente
     * @return una bebida nueva
     */
    protected abstract Bebida crearBebida(Tamanio tamanio);

    /**
     * Nombre de la estación, para la bitácora.
     *
     * @return nombre de la estación
     */
    public abstract String obtenerNombreEstacion();

    /**
     * Atiende un pedido: es el algoritmo común que <i>usa</i> el método
     * fábrica sin saber qué clase concreta recibirá.
     *
     * @param tamanio tamaño solicitado
     * @return la bebida lista para entregar
     */
    public Bebida atenderPedido(Tamanio tamanio) {
        Objects.requireNonNull(tamanio, "Se debe indicar el tamaño");
        Bebida bebida = crearBebida(tamanio);   // <- aquí actúa el Factory Method
        // La estación verifica que la receta tenga pasos antes de entregar.
        if (bebida.obtenerPasosPreparacion().isEmpty()) {
            throw new IllegalStateException("La bebida no tiene receta");
        }
        bebidasEntregadas.add(bebida);
        return bebida;
    }

    /**
     * Devuelve las bebidas entregadas en el turno.
     *
     * @return lista de solo lectura
     */
    public List<Bebida> obtenerBebidasEntregadas() {
        return Collections.unmodifiableList(bebidasEntregadas);
    }
}

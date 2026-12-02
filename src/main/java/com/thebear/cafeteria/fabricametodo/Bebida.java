package com.thebear.cafeteria.fabricametodo;

import java.math.BigDecimal;
import java.util.List;

/**
 * <b>Producto</b> del patrón Factory Method.
 *
 * <p>Define lo que toda bebida de la cafetería sabe hacer, sin importar si
 * es caliente, fría o de té. Las estaciones de bebidas trabajan contra
 * esta interfaz y nunca contra las clases concretas.</p>
 */
public interface Bebida {

    /**
     * Nombre comercial de la bebida.
     *
     * @return nombre, por ejemplo "Cappuccino"
     */
    String obtenerNombre();

    /**
     * Tamaño solicitado por el cliente.
     *
     * @return tamaño de la bebida
     */
    Tamanio obtenerTamanio();

    /**
     * Precio final de la bebida, ya considerando el tamaño.
     *
     * @return precio en pesos mexicanos
     */
    BigDecimal obtenerPrecio();

    /**
     * Indica si la bebida se sirve caliente.
     *
     * @return {@code true} si es caliente
     */
    boolean esCaliente();

    /**
     * Pasos de preparación de la bebida, en orden.
     *
     * @return lista inmutable de pasos
     */
    List<String> obtenerPasosPreparacion();
}

package com.thebear.cafeteria.casosdeuso;

import com.thebear.cafeteria.fabricametodo.Bebida;
import com.thebear.cafeteria.fabricametodo.EstacionBarFrio;
import com.thebear.cafeteria.fabricametodo.EstacionBebidas;
import com.thebear.cafeteria.fabricametodo.EstacionCafeCaliente;
import com.thebear.cafeteria.fabricametodo.EstacionTe;
import com.thebear.cafeteria.fabricametodo.Tamanio;

import java.util.ArrayList;
import java.util.List;

/**
 * <b>CU-02 · Atender pedidos de bebidas por estación</b> (Factory Method).
 *
 * <p>El cajero envía cada pedido a la estación correspondiente. El código
 * que atiende es el mismo para todas; cada estación decide qué bebida crea.</p>
 */
public class CasoUsoAtenderBebidas implements CasoDeUso {

    /**
     * Crea una instancia de {@code CasoUsoAtenderBebidas}.
     */
    public CasoUsoAtenderBebidas() {
        // Sin estado inicial que configurar.
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerNombre() {
        return "CU-02 Atender pedidos de bebidas por estación";
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerPatron() {
        return "Factory Method";
    }

    /** {@inheritDoc} */
    @Override
    public List<String> ejecutar() {
        List<String> bitacora = new ArrayList<>();

        // Se trabaja contra la abstracción EstacionBebidas.
        List<EstacionBebidas> estaciones = List.of(
                new EstacionCafeCaliente(), new EstacionBarFrio(), new EstacionTe());
        Tamanio[] tamanios = {Tamanio.MEDIANO, Tamanio.GRANDE, Tamanio.CHICO};

        for (int i = 0; i < estaciones.size(); i++) {
            EstacionBebidas estacion = estaciones.get(i);
            Bebida bebida = estacion.atenderPedido(tamanios[i]);
            bitacora.add(estacion.obtenerNombreEstacion() + " → " + bebida);
            bitacora.add("   Pasos: " + String.join(" | ", bebida.obtenerPasosPreparacion()));
        }
        return bitacora;
    }
}

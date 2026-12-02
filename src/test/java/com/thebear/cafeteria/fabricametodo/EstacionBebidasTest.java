package com.thebear.cafeteria.fabricametodo;

import com.thebear.cafeteria.util.Moneda;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas del patrón Factory Method: cada estación crea su bebida.
 */
public class EstacionBebidasTest {

    /**
     * Crea una instancia de {@code EstacionBebidasTest}.
     */
    public EstacionBebidasTest() {
        // Sin estado inicial que configurar.
    }

    /** La estación caliente fabrica cappuccinos. */
    @Test
    public void estacionCalienteCreaCappuccino() {
        Bebida bebida = new EstacionCafeCaliente().atenderPedido(Tamanio.CHICO);
        assertTrue(bebida instanceof Cappuccino);
        assertTrue(bebida.esCaliente());
    }

    /** El bar frío fabrica cold brew, que no es caliente. */
    @Test
    public void barFrioCreaColdBrew() {
        Bebida bebida = new EstacionBarFrio().atenderPedido(Tamanio.CHICO);
        assertTrue(bebida instanceof ColdBrew);
        assertFalse(bebida.esCaliente());
    }

    /** La estación de té fabrica chai latte. */
    @Test
    public void estacionTeCreaChai() {
        assertTrue(new EstacionTe().atenderPedido(Tamanio.CHICO) instanceof TeChaiLatte);
    }

    /** El precio se ajusta según el factor del tamaño. */
    @Test
    public void elPrecioDependeDelTamanio() {
        EstacionBebidas estacion = new EstacionCafeCaliente();
        assertEquals(Moneda.de("55.00"), estacion.atenderPedido(Tamanio.CHICO).obtenerPrecio());
        assertEquals(Moneda.de("66.00"), estacion.atenderPedido(Tamanio.MEDIANO).obtenerPrecio());
        assertEquals(Moneda.de("77.00"), estacion.atenderPedido(Tamanio.GRANDE).obtenerPrecio());
    }

    /** La estación registra cada bebida entregada. */
    @Test
    public void registraLasBebidasEntregadas() {
        EstacionBebidas estacion = new EstacionBarFrio();
        estacion.atenderPedido(Tamanio.CHICO);
        estacion.atenderPedido(Tamanio.GRANDE);
        assertEquals(2, estacion.obtenerBebidasEntregadas().size());
    }

    /** Se puede agregar una estación nueva sin tocar el creador (abierto/cerrado). */
    @Test
    public void admiteNuevasEstacionesSinModificarElCreador() {
        EstacionBebidas estacionMatcha = new EstacionBebidas() {
            @Override
            protected Bebida crearBebida(Tamanio tamanio) {
                return new BebidaBase("Matcha Latte", Moneda.de("65.00"), tamanio) {
                    @Override
                    public boolean esCaliente() {
                        return true;
                    }

                    @Override
                    public java.util.List<String> obtenerPasosPreparacion() {
                        return java.util.List.of("Batir matcha", "Agregar leche");
                    }
                };
            }

            @Override
            public String obtenerNombreEstacion() {
                return "Estación de matcha";
            }
        };
        assertEquals("Matcha Latte", estacionMatcha.atenderPedido(Tamanio.CHICO).obtenerNombre());
    }

    /** Sin tamaño, el pedido no se acepta. */
    @Test(expected = NullPointerException.class)
    public void rechazaPedidoSinTamanio() {
        new EstacionTe().atenderPedido(null);
    }
}

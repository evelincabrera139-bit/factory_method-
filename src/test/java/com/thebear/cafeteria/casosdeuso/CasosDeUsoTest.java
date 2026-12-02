package com.thebear.cafeteria.casosdeuso;

import com.thebear.cafeteria.AplicacionCafeteria;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Pruebas de integración del caso de uso CU-02 (Factory Method): se ejecuta de principio a fin.
 */
public class CasosDeUsoTest {

    /**
     * Crea una instancia de {@code CasosDeUsoTest}.
     */
    public CasosDeUsoTest() {
        // Sin estado inicial que configurar.
    }

    /** El catálogo contiene el caso de uso del patrón y produce bitácora. */
    @Test
    public void elCasoDeUsoSeEjecuta() {
        List<CasoDeUso> casos = AplicacionCafeteria.catalogoCasosDeUso();
        assertEquals(1, casos.size());
        assertEquals("Factory Method", casos.get(0).obtenerPatron());
        assertFalse(casos.get(0).ejecutar().isEmpty());
    }

    /** Cada estación produce su bebida y la bitácora lo registra. */
    @Test
    public void cadaEstacionEntregaSuBebida() {
        String bitacora = String.join("\n", new CasoUsoAtenderBebidas().ejecutar());
        assertTrue(bitacora.contains("Estación de café caliente → Cappuccino"));
        assertTrue(bitacora.contains("Bar frío → Cold Brew"));
        assertTrue(bitacora.contains("Estación de té → Chai Latte"));
    }
}

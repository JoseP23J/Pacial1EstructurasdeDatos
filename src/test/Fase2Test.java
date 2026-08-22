package test;

import logica.Satellite;
import modelo.Bag;
import modelo.Parcela;
import org.junit.Test;

import static org.junit.Assert.*;

public class Fase2Test {

    // ---------- PRUEBAS DE LA BOLSA (Bag) ----------

    @Test
    public void agregarYContarEnLaBolsa() {
        Bag<Character> bolsa = new Bag<>();
        bolsa.agregar('P');
        bolsa.agregar('P');
        bolsa.agregar('I');

        assertEquals(2, bolsa.contar('P'));
        assertEquals(1, bolsa.contar('I'));
        assertEquals(3, bolsa.size());
    }

    @Test
    public void sacarDeLaBolsaSoloQuitaUnaOcurrencia() {
        Bag<Character> bolsa = new Bag<>();
        bolsa.agregar('P');
        bolsa.agregar('P');

        boolean seSaco = bolsa.sacar('P');

        assertTrue(seSaco);
        assertEquals(1, bolsa.contar('P')); // solo se quito una, no las dos
    }

    @Test
    public void sacarUnElementoQueNoExisteDevuelveFalse() {
        Bag<Character> bolsa = new Bag<>();
        bolsa.agregar('P');

        boolean seSaco = bolsa.sacar('I'); // 'I' no esta en la bolsa

        assertFalse(seSaco);
    }

    @Test
    public void bolsaVaciaSeDetectaCorrectamente() {
        Bag<Character> bolsa = new Bag<>();
        assertTrue(bolsa.estaVacia());

        bolsa.agregar('P');
        assertFalse(bolsa.estaVacia());
    }

    // ---------- PRUEBAS DE PARCELA (equals, hashCode, toString) ----------

    @Test
    public void dosParcelasConMismaLatLonSonIguales() {
        String[] telemetria = {"1", "2", "+"};
        Parcela p1 = new Parcela(10.5, -70.2, telemetria);
        Parcela p2 = new Parcela(10.5, -70.2, telemetria);

        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    public void dosParcelasConDistintaLatLonNoSonIguales() {
        Parcela p1 = new Parcela(10.5, -70.2, new String[]{"1"});
        Parcela p2 = new Parcela(20.0, -70.2, new String[]{"1"});

        assertNotEquals(p1, p2);
    }

    @Test
    public void toStringDeLaParcelaNoQuedaVacio() {
        Parcela p = new Parcela(0, 0, new String[]{"5"});
        assertNotNull(p.toString());
        assertTrue(p.toString().length() > 0);
    }

    // ---------- PRUEBAS DEL TRIAGE (Satellite) ----------
    // Aqui armamos telemetrias a mano para forzar cada uno de los 4 resultados posibles.

    @Test
    public void parcelaConNTPositivoYVitaminasSuficientesQuedaNutrida() {

        Satellite satellite = new Satellite();

        // metemos manualmente 10 P y 10 I a la bolsa (sin usar random, para que la prueba sea repetible)
        for (int i = 0; i < 10; i++) {
            satellite.agregarVitaminaManual('P');
            satellite.agregarVitaminaManual('I');
        }

        // "3 4 +" -> NT = 7 (positivo). apila 3(impar), 4(par), 7(impar) -> 1 P, 2 I requeridos
        Parcela parcela = new Parcela(0, 0, new String[]{"3", "4", "+"});
        satellite.agregarParcela(parcela);

        satellite.iniciarSimulacion();

        assertEquals("NUTRIDA", parcela.getEstadoFinal());
        assertEquals(1, satellite.getTotalNutridas());
    }

    @Test
    public void parcelaConNTMenorOIgualACeroQuedaMuertaPorToxicidad() {

        Satellite satellite = new Satellite();
        satellite.agregarVitaminaManual('P');
        satellite.agregarVitaminaManual('I');

        // "3 3 -" -> NT = 0 (Caso B: NT <= 0)
        Parcela parcela = new Parcela(0, 0, new String[]{"3", "3", "-"});
        satellite.agregarParcela(parcela);

        satellite.iniciarSimulacion();

        assertEquals("MUERTA POR TOXICIDAD", parcela.getEstadoFinal());
        assertEquals(1, satellite.getTotalMuertasToxicidad());
    }

    @Test
    public void parcelaConVitaminasInsuficientesQuedaMuertaPorEscasez() {

        Satellite satellite = new Satellite();
        // a proposito dejamos la bolsa casi vacia (solo 1 P y 0 I)
        satellite.agregarVitaminaManual('P');

        // "3 4 +" -> NT = 7 (positivo), pide 1 P y 2 I, pero solo hay 1 P y 0 I disponibles
        Parcela parcela = new Parcela(0, 0, new String[]{"3", "4", "+"});
        satellite.agregarParcela(parcela);

        satellite.iniciarSimulacion();

        assertEquals("MUERTA POR ESCASEZ", parcela.getEstadoFinal());
        assertEquals(1, satellite.getTotalMuertasEscasez());
    }

    @Test
    public void telemetriaCorruptaQuedaDescartadaPorErrorDeHardware() {

        Satellite satellite = new Satellite();
        satellite.agregarVitaminaManual('P');
        satellite.agregarVitaminaManual('I');

        // "POP" sobre una pila vacia -> lanza excepcion -> NT = -999
        Parcela parcela = new Parcela(0, 0, new String[]{"POP"});
        satellite.agregarParcela(parcela);

        satellite.iniciarSimulacion();

        assertEquals("DESCARTADA POR ERROR DE HARDWARE", parcela.getEstadoFinal());
        assertEquals(-999, parcela.getNivelToxicidad());
        assertEquals(1, satellite.getTotalDescartadas());
    }

    @Test
    public void nutrirUnaParcelaDescuentaExactamenteLoRequeridoDeLaBolsa() {

        Satellite satellite = new Satellite();
        for (int i = 0; i < 5; i++) {
            satellite.agregarVitaminaManual('P');
            satellite.agregarVitaminaManual('I');
        }

        // "3 4 +" -> requiere 1 P y 2 I
        Parcela parcela = new Parcela(0, 0, new String[]{"3", "4", "+"});
        satellite.agregarParcela(parcela);

        satellite.iniciarSimulacion();

        assertEquals(4, satellite.contarVitaminaDisponible('P')); // 5 - 1
        assertEquals(3, satellite.contarVitaminaDisponible('I')); // 5 - 2
    }
}
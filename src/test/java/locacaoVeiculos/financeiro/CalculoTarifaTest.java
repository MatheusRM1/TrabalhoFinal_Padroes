package locacaoVeiculos.financeiro;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class CalculoTarifaTest {

    @Test
    void deveCalcularTarifaDiariaComum() {
        CalculoTarifa tarifa = new TarifaDiariaComum();
        assertEquals(100.0, tarifa.calcular(1, 100.0), 0.001);
    }

    @Test
    void deveCalcularTarifaSemanalSemDescontoParaMenosDeSeteDiarias() {
        CalculoTarifa tarifa = new TarifaSemanalComDesconto();
        assertEquals(100.0, tarifa.calcular(1, 100.0), 0.001);
    }

    @Test
    void deveCalcularTarifaSemanalComDescontoParaSeteOuMaisDiarias() {
        CalculoTarifa tarifa = new TarifaSemanalComDesconto();
        assertEquals(59.5, tarifa.calcular(7, 10.0), 0.001);
    }

    @Test
    void deveCalcularTarifaComSeguro() {
        CalculoTarifa tarifa = new AdicionalSeguro(new TarifaDiariaComum());
        assertEquals(130.0, tarifa.calcular(1, 100.0), 0.001);
    }

    @Test
    void deveCalcularTarifaComGps() {
        CalculoTarifa tarifa = new AdicionalGps(new TarifaDiariaComum());
        assertEquals(115.0, tarifa.calcular(1, 100.0), 0.001);
    }

    @Test
    void deveCalcularTarifaComCadeiraBebe() {
        CalculoTarifa tarifa = new AdicionalCadeiraBebe(new TarifaDiariaComum());
        assertEquals(120.0, tarifa.calcular(1, 100.0), 0.001);
    }

    @Test
    void deveCalcularTarifaComTodosOsAdicionaisESemanal() {
        CalculoTarifa tarifa = new AdicionalSeguro(
                new AdicionalGps(
                        new AdicionalCadeiraBebe(new TarifaSemanalComDesconto())
                )
        );
        // 7 * 10 * 0.85 = 59.5 + 7 * (30 + 15 + 20) = 59.5 + 455.0 = 514.5
        assertEquals(514.5, tarifa.calcular(7, 10.0), 0.001);
    }

    @Test
    void deveRejeitarTarifaBaseNulaNoDecorator() {
        try {
            new AdicionalSeguro(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Tarifa base é obrigatória.", e.getMessage());
        }
    }
}

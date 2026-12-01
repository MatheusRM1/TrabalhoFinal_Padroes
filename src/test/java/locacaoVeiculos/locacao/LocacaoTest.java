package locacaoVeiculos.locacao;

import locacaoVeiculos.cliente.Cliente;
import locacaoVeiculos.financeiro.TarifaDiariaComum;
import locacaoVeiculos.reserva.Reserva;
import locacaoVeiculos.veiculo.Categoria;
import locacaoVeiculos.veiculo.Veiculo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class LocacaoTest {

    private Cliente cliente;
    private Veiculo veiculo;
    private Reserva reserva;
    private Locacao locacao;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("Ana", "111.111.111-11", "ana@email.com");
        Categoria categoria = new Categoria("SUV", 1.0);
        veiculo = new Veiculo("ABC-1111", "Nivus", categoria, 100);
        reserva = new Reserva(
                cliente, categoria,
                LocalDate.of(2026, 7, 1),
                LocalDate.of(2026, 7, 1),
                new TarifaDiariaComum()
        );
        reserva.confirmar();
        locacao = new Locacao(reserva, veiculo, LocalDate.of(2026, 7, 1));
    }

    @Test
    void deveIniciarAtivaEMarcarVeiculoIndisponivel() {
        assertEquals(LocacaoAtiva.getInstance(), locacao.getEstado());
        assertFalse(veiculo.isDisponivel());
        assertEquals(100, locacao.getKmInicial());
    }

    @Test
    void deveEncerrarSemAtrasoMantendoValorEstimadoELiberandoVeiculo() {
        assertTrue(locacao.encerrar(LocalDate.of(2026, 7, 1), 120));
        assertEquals(LocacaoEncerrada.getInstance(), locacao.getEstado());
        assertEquals(1.0, locacao.getValorFinal(), 0.001);
        assertTrue(veiculo.isDisponivel());
        assertEquals(120, veiculo.getKm());
        assertEquals("Ana (ana@email.com): Locação encerrada em 2026-07-01. Valor final: R$ 1.0.",
                cliente.getUltimaNotificacao());
    }

    @Test
    void deveAplicarMultaPorAtrasoNaDevolucao() {
        assertTrue(locacao.encerrar(LocalDate.of(2026, 7, 2), 150));
        // 1 dias de atraso * 1.0 * 1.20 = 480.0 + 600.0 = 1080.0
        assertEquals(2.20, locacao.getValorFinal(), 0.001);
    }

    @Test
    void naoDeveEncerrarComDataNula() {
        try {
            locacao.encerrar(null, 5100);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Data de devolução não pode ser anterior à retirada.", e.getMessage());
        }
    }

    @Test
    void naoDeveEncerrarComDataAnteriorARetirada() {
        try {
            locacao.encerrar(LocalDate.of(2026, 6, 30), 5100);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Data de devolução não pode ser anterior à retirada.", e.getMessage());
        }
    }

    @Test
    void naoDeveEncerrarLocacaoJaEncerrada() {
        assertTrue(locacao.encerrar(LocalDate.of(2026, 7, 1), 150));
        assertFalse(locacao.encerrar(LocalDate.of(2026, 7, 5), 160));
        assertEquals(LocacaoEncerrada.getInstance(), locacao.getEstado());
    }
}

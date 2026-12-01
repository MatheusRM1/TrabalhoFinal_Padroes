package locacaoVeiculos.reserva;

import locacaoVeiculos.cliente.Cliente;
import locacaoVeiculos.financeiro.TarifaDiariaComum;
import locacaoVeiculos.financeiro.TarifaSemanalComDesconto;
import locacaoVeiculos.veiculo.Categoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    private Cliente cliente;
    private Categoria categoria;
    private LocalDate inicio;
    private LocalDate fim;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("Maria", "111.111.111-11", "eu@email.com");
        categoria = new Categoria("Hatch", 100.0);
        inicio = LocalDate.of(2026, 5, 1);
        fim = LocalDate.of(2026, 5, 1);
    }

    @Test
    void deveCriarReservaPendenteComValorEstimadoECobrancaMinimaDeUmaDiaria() {
        Reserva reservaMesmoDia = new Reserva(cliente, categoria, inicio, inicio, new TarifaDiariaComum());
        assertEquals(ReservaPendente.getInstance(), reservaMesmoDia.getEstado());
        assertEquals("Pendente", reservaMesmoDia.getEstado().getNome());
        assertEquals(100.0, reservaMesmoDia.getValorEstimado(), 0.001);
        assertFalse(reservaMesmoDia.podeGerarLocacao());
    }

    @Test
    void deveAplicarEstrategiaSemanalNaReserva() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, LocalDate.of(2026, 5, 8), new TarifaSemanalComDesconto());
        //100 * 7 = 700 - 15% = 595
        assertEquals(595.0, reserva.getValorEstimado(), 0.001);
    }

    @Test
    void deveRejeitarInicioNulo() {
        try {
            new Reserva(cliente, categoria, null, fim, new TarifaDiariaComum());
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Periodo de reserva invalido.", e.getMessage());
        }
    }

    @Test
    void deveRejeitarFimNulo() {
        try {
            new Reserva(cliente, categoria, inicio, null, new TarifaDiariaComum());
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Periodo de reserva invalido.", e.getMessage());
        }
    }

    @Test
    void deveRejeitarFimAnteriorAoInicio() {
        try {
            new Reserva(cliente, categoria, inicio, inicio.minusDays(1), new TarifaDiariaComum());
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Periodo de reserva invalido.", e.getMessage());
        }
    }

    @Test
    void deveRejeitarEstrategiaTarifaNula() {
        try {
            new Reserva(cliente, categoria, inicio, fim, null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Tarifa é obrigatoria.", e.getMessage());
        }
    }

    @Test
    void deveConfirmarReservaPendenteENotificarCliente() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, fim, new TarifaDiariaComum());
        assertTrue(reserva.confirmar());
        assertEquals(ReservaConfirmada.getInstance(), reserva.getEstado());
        assertTrue(reserva.podeGerarLocacao());
        assertEquals("Maria (eu@email.com): Reserva confirmada para 2026-05-01 a 2026-05-01 (estimativa: R$ 100.0).",
                cliente.getUltimaNotificacao());
    }

    @Test
    void deveCancelarReservaPendenteENotificarCliente() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, fim, new TarifaDiariaComum());
        assertTrue(reserva.cancelar());
        assertEquals(ReservaCancelada.getInstance(), reserva.getEstado());
        assertFalse(reserva.podeGerarLocacao());
        assertEquals("Maria (eu@email.com): Reserva cancelada.", cliente.getUltimaNotificacao());
    }

    @Test
    void naoDeveConfirmarReservaConfirmada() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, fim, new TarifaDiariaComum());
        reserva.confirmar();
        assertFalse(reserva.confirmar());
        assertEquals(ReservaConfirmada.getInstance(), reserva.getEstado());
    }

    @Test
    void deveCancelarReservaConfirmada() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, fim, new TarifaDiariaComum());
        reserva.confirmar();
        assertTrue(reserva.cancelar());
        assertEquals(ReservaCancelada.getInstance(), reserva.getEstado());
    }

    @Test
    void naoDeveConfirmarOuCancelarReservaCancelada() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, fim, new TarifaDiariaComum());
        reserva.cancelar();
        assertFalse(reserva.confirmar());
        assertFalse(reserva.cancelar());
        assertEquals(ReservaCancelada.getInstance(), reserva.getEstado());
    }

    @Test
    void deveArmazenarEstadosNoMemento() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, fim, new TarifaDiariaComum());
        reserva.confirmar();
        reserva.cancelar();
        assertEquals(3, reserva.getEstados().size());
    }

    @Test
    void deveRestaurarEstadoAnteriorPeloMemento() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, fim, new TarifaDiariaComum());
        reserva.confirmar();
        reserva.cancelar();
        reserva.restauraEstado(1);
        assertEquals(ReservaConfirmada.getInstance(), reserva.getEstado());
    }

    @Test
    void deveLancarExcecaoParaIndiceInvalidoNoMemento() {
        Reserva reserva = new Reserva(cliente, categoria, inicio, fim, new TarifaDiariaComum());
        try {
            reserva.restauraEstado(1);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }
}

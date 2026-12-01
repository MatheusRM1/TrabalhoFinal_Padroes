package locacaoVeiculos.app;

import locacaoVeiculos.cliente.Cliente;
import locacaoVeiculos.financeiro.TarifaDiariaComum;
import locacaoVeiculos.financeiro.TarifaSemanalComDesconto;
import locacaoVeiculos.locacao.ContratoDigital;
import locacaoVeiculos.locacao.ContratoFisico;
import locacaoVeiculos.locacao.Locacao;
import locacaoVeiculos.reserva.Reserva;
import locacaoVeiculos.reserva.ReservaCancelada;
import locacaoVeiculos.reserva.ReservaConfirmada;
import locacaoVeiculos.veiculo.Categoria;
import locacaoVeiculos.veiculo.Veiculo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    private App app;
    private Cliente cliente;
    private Categoria categoria;
    private Veiculo veiculo;

    @BeforeEach
    void setUp() {
        app = new App();
        cliente = app.cadastrarCliente("Carlos", "000.000.000-00", "eu@email.com");
        categoria = app.cadastrarCategoria("Hatch", 1.0);
        veiculo = app.cadastrarVeiculo("ABC-2026", "HB20", categoria, 100);
    }

    @Test
    void deveExecutarFluxoCompletoComContratoDigitalENotificacoes() {
        Reserva reserva = app.criarReserva(
                cliente, categoria,
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2026, 8, 8),
                new TarifaSemanalComDesconto()
        );

        assertTrue(app.confirmarReserva(reserva));
        assertEquals(ReservaConfirmada.getInstance(), reserva.getEstado());

        Locacao locacao = app.realizarRetirada(reserva, LocalDate.of(2026, 8, 1), "Digital");
        assertTrue(locacao.getContrato() instanceof ContratoDigital);
        assertFalse(veiculo.isDisponivel());

        double valorFinal = app.devolverVeiculo(locacao, LocalDate.of(2026, 8, 8), 200);
        assertEquals(5.95, valorFinal, 0.001);
        assertTrue(veiculo.isDisponivel());
        assertEquals("Carlos (eu@email.com): Locação encerrada em 2026-08-08. Valor final: R$ 5.95.",
                cliente.getUltimaNotificacao());
    }

    @Test
    void deveExecutarRetiradaComContratoFisico() {
        Reserva reserva = app.criarReserva(
                cliente, categoria,
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2026, 8, 3),
                new TarifaDiariaComum()
        );
        app.confirmarReserva(reserva);

        Locacao locacao = app.realizarRetirada(reserva, LocalDate.of(2026, 8, 1), "Fisico");
        assertTrue(locacao.getContrato() instanceof ContratoFisico);
    }

    @Test
    void deveCancelarReserva() {
        Reserva reserva = app.criarReserva(
                cliente, categoria,
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2026, 8, 3),
                new TarifaDiariaComum()
        );

        assertTrue(app.cancelarReserva(reserva));
        assertEquals(ReservaCancelada.getInstance(), reserva.getEstado());
        assertFalse(app.confirmarReserva(reserva));
    }

    @Test
    void deveLancarExcecaoParaReservaNula() {
        try {
            app.confirmarReserva(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Reserva é obrigatória.", e.getMessage());
        }
        try {
            app.cancelarReserva(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Reserva é obrigatória.", e.getMessage());
        }
        try {
            app.realizarRetirada(null, LocalDate.of(2026, 8, 1), "Digital");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Reserva é obrigatória.", e.getMessage());
        }
    }

    @Test
    void naoDeveRealizarRetiradaDeReservaNaoConfirmada() {
        Reserva reserva = app.criarReserva(
                cliente, categoria,
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2026, 8, 3),
                new TarifaDiariaComum()
        );

        try {
            app.realizarRetirada(reserva, LocalDate.of(2026, 8, 1), "Digital");
            fail();
        } catch (IllegalStateException e) {
            assertEquals("A reserva precisa estar confirmada para realizar a retirada.", e.getMessage());
        }
    }

    @Test
    void naoDeveRealizarRetiradaSemTipoContratoValido() {
        Reserva reserva = app.criarReserva(
                cliente, categoria,
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2026, 8, 3),
                new TarifaDiariaComum()
        );
        app.confirmarReserva(reserva);

        try {
            app.realizarRetirada(reserva, LocalDate.of(2026, 8, 1), null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Tipo de contrato é obrigatório.", e.getMessage());
        }
        try {
            app.realizarRetirada(reserva, LocalDate.of(2026, 8, 1), "   ");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contrato inexistente", e.getMessage());
        }
    }

    @Test
    void naoDeveRealizarRetiradaSemVeiculoDisponivel() {
        veiculo.marcarIndisponivel();
        Reserva reserva = app.criarReserva(
                cliente, categoria,
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2026, 8, 3),
                new TarifaDiariaComum()
        );
        app.confirmarReserva(reserva);

        try {
            app.realizarRetirada(reserva, LocalDate.of(2026, 8, 1), "Digital");
            fail();
        } catch (IllegalStateException e) {
            assertEquals("Nenhum veículo disponível para a categoria: Hatch", e.getMessage());
        }
    }

    @Test
    void deveLancarExcecaoAoDevolverLocacaoNulaOuJaEncerrada() {
        try {
            app.devolverVeiculo(null, LocalDate.of(2026, 8, 3), 12100);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Locação é obrigatória.", e.getMessage());
        }

        Reserva reserva = app.criarReserva(
                cliente, categoria,
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2026, 8, 3),
                new TarifaDiariaComum()
        );
        app.confirmarReserva(reserva);
        Locacao locacao = app.realizarRetirada(reserva, LocalDate.of(2026, 8, 1), "Digital");
        app.devolverVeiculo(locacao, LocalDate.of(2026, 8, 3), 12100);

        try {
            app.devolverVeiculo(locacao, LocalDate.of(2026, 8, 4), 12200);
            fail();
        } catch (IllegalStateException e) {
            assertEquals("A locação já está encerrada.", e.getMessage());
        }
    }
}

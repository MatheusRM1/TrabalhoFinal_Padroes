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

class GeradorContratoTest {

    private Locacao locacao;

    @BeforeEach
    void setUp() {
        Cliente cliente = new Cliente("João", "111.111.111-11", "joao@email.com");
        Categoria categoria = new Categoria("Sedan", 100.0);
        Veiculo veiculo = new Veiculo("ABC-1234", "HB20", categoria, 10000);
        Reserva reserva = new Reserva(
                cliente, categoria,
                LocalDate.of(2026, 6, 1),
                LocalDate.of(2026, 6, 1),
                new TarifaDiariaComum()
        );
        reserva.confirmar();
        locacao = new Locacao(reserva, veiculo, LocalDate.of(2026, 6, 1));
    }

    @Test
    void deveGerarContratoDigital() {
        Contrato contrato = GeradorContrato.obterContrato("Digital");
        assertTrue(contrato instanceof ContratoDigital);

        contrato.configurar("CD-1", locacao, 100.0);
        assertEquals(
                "Contrato Nº CD-1  Cliente: João  Veículo: ABC-1234  Retirada: 2026-06-01\n"
                        + "Formalizacao eletronica enviada via Email com aceite registrado.\n"
                        + "Valor : R$ 100.0 | Status : Ativa",
                contrato.gerarConteudo()
        );
    }

    @Test
    void deveGerarContratoFisico() {
        Contrato contrato = GeradorContrato.obterContrato("Fisico");
        assertTrue(contrato instanceof ContratoFisico);

        ((ContratoFisico) contrato).setLocalRetirada("Aeroporto");
        contrato.configurar("CF-1", locacao, 100.0);
        assertEquals(
                "Contrato Nº CF-1  Cliente: João  Veículo: ABC-1234  Retirada: 2026-06-01\n"
                        + "Via impressa assinada presencialmente no balcão (Aeroporto).\n"
                        + "Valor : R$ 100.0 | Status : Ativa",
                contrato.gerarConteudo()
        );
    }

    @Test
    void deveLancarExcecaoParaContratoInexistente() {
        try {
            GeradorContrato.obterContrato("Inexistente");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Contrato inexistente", e.getMessage());
        }
    }
}

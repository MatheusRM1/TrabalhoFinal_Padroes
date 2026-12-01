package locacaoVeiculos.reserva;

import locacaoVeiculos.financeiro.TarifaDiariaComum;
import locacaoVeiculos.cliente.Cliente;
import locacaoVeiculos.veiculo.Categoria;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservaBuilderTest {

    @Test
    void deveConstruirReservaValidaPeloBuilder() {
        Cliente cliente = new Cliente("Pedro", "111.111.111-11", "eu@email.com");
        Categoria categoria = new Categoria("Hatch", 100.0);

        Reserva reserva = new ReservaBuilder()
                .setCliente(cliente)
                .setCategoria(categoria)
                .setInicio(LocalDate.of(2026, 9, 1))
                .setFim(LocalDate.of(2026, 9, 1))
                .setEstrategiaTarifa(new TarifaDiariaComum())
                .build();

        assertEquals(cliente, reserva.getCliente());
        assertEquals(categoria, reserva.getCategoria());
        assertEquals(100.0, reserva.getValorEstimado(), 0.001);
        assertEquals(ReservaPendente.getInstance(), reserva.getEstado());
    }

    @Test
    void deveLancarExcecaoParaClienteNuloNoBuilder() {
        Categoria categoria = new Categoria("Hatch", 100.0);
        ReservaBuilder builder = new ReservaBuilder()
                .setCategoria(categoria)
                .setInicio(LocalDate.of(2026, 9, 1))
                .setFim(LocalDate.of(2026, 9, 1))
                .setEstrategiaTarifa(new TarifaDiariaComum());

        try {
            builder.build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Cliente inválido", e.getMessage());
        }
    }

    @Test
    void deveLancarExcecaoParaCategoriaNulaNoBuilder() {
        Cliente cliente = new Cliente("Pedro", "111.111.111-22", "pedro@email.com");
        ReservaBuilder builder = new ReservaBuilder()
                .setCliente(cliente)
                .setInicio(LocalDate.of(2026, 9, 1))
                .setFim(LocalDate.of(2026, 9, 1))
                .setEstrategiaTarifa(new TarifaDiariaComum());

        try {
            builder.build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Categoria inválida", e.getMessage());
        }
    }
}

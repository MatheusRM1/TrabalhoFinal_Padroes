package locacaoVeiculos.reserva;

import locacaoVeiculos.financeiro.CalculoTarifa;
import locacaoVeiculos.cliente.Cliente;
import locacaoVeiculos.veiculo.Categoria;

import java.time.LocalDate;

public class ReservaBuilder {

    private Cliente cliente;
    private Categoria categoria;
    private LocalDate inicio;
    private LocalDate fim;
    private CalculoTarifa estrategiaTarifa;

    public ReservaBuilder setCliente(Cliente cliente) {
        this.cliente = cliente;
        return this;
    }

    public ReservaBuilder setCategoria(Categoria categoria) {
        this.categoria = categoria;
        return this;
    }

    public ReservaBuilder setInicio(LocalDate inicio) {
        this.inicio = inicio;
        return this;
    }

    public ReservaBuilder setFim(LocalDate fim) {
        this.fim = fim;
        return this;
    }

    public ReservaBuilder setEstrategiaTarifa(CalculoTarifa estrategiaTarifa) {
        this.estrategiaTarifa = estrategiaTarifa;
        return this;
    }

    public Reserva build() {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("Categoria inválida");
        }
        return new Reserva(cliente, categoria, inicio, fim, estrategiaTarifa);
    }
}

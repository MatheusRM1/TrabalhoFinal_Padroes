package locacaoVeiculos.app;

import locacaoVeiculos.veiculo.Categoria;
import locacaoVeiculos.veiculo.CategoriaFactory;
import locacaoVeiculos.cliente.Cliente;
import locacaoVeiculos.veiculo.Veiculo;
import locacaoVeiculos.financeiro.CalculoTarifa;
import locacaoVeiculos.locacao.Contrato;
import locacaoVeiculos.locacao.GeradorContrato;
import locacaoVeiculos.locacao.Locacao;
import locacaoVeiculos.reserva.Reserva;
import locacaoVeiculos.reserva.ReservaBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class App {

    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Categoria> categorias = new ArrayList<>();
    private final List<Veiculo> veiculos = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();
    private final List<Locacao> locacoes = new ArrayList<>();

    public Cliente cadastrarCliente(String nome, String documento, String email) {
        Cliente cliente = new Cliente(nome, documento, email);
        clientes.add(cliente);
        return cliente;
    }

    public Categoria cadastrarCategoria(String nome, double valorDiariaBase) {
        Categoria categoria = CategoriaFactory.getCategoria(nome, valorDiariaBase);
        if (!categorias.contains(categoria)) {
            categorias.add(categoria);
        }
        return categoria;
    }

    public Veiculo cadastrarVeiculo(String placa, String modelo, Categoria categoria, int km) {
        Veiculo veiculo = new Veiculo(placa, modelo, categoria, km);
        veiculos.add(veiculo);
        return veiculo;
    }

    public Reserva criarReserva(
            Cliente cliente,
            Categoria categoria,
            LocalDate inicio,
            LocalDate fim,
            CalculoTarifa estrategiaTarifa
    ) {
        Reserva reserva = new ReservaBuilder()
                .setCliente(cliente)
                .setCategoria(categoria)
                .setInicio(inicio)
                .setFim(fim)
                .setEstrategiaTarifa(estrategiaTarifa)
                .build();
        reservas.add(reserva);
        return reserva;
    }

    public boolean confirmarReserva(Reserva reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva é obrigatória.");
        }
        return reserva.confirmar();
    }

    public boolean cancelarReserva(Reserva reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva é obrigatória.");
        }
        return reserva.cancelar();
    }

    public Locacao realizarRetirada(Reserva reserva, LocalDate dataRetirada, String tipoContrato) {
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva é obrigatória.");
        }
        if (!reserva.podeGerarLocacao()) {
            throw new IllegalStateException("A reserva precisa estar confirmada para realizar a retirada.");
        }
        if (tipoContrato == null || tipoContrato.isBlank()) {
            throw new IllegalArgumentException("Tipo de contrato é obrigatório.");
        }

        Veiculo veiculoDisponivel = buscarVeiculoDisponivel(reserva.getCategoria());
        Locacao locacao = new Locacao(reserva, veiculoDisponivel, dataRetirada);
        Contrato contrato = GeradorContrato.obterContrato(tipoContrato);
        contrato.configurar("C-" + (locacoes.size() + 1), locacao, reserva.getValorEstimado());
        locacao.atribuirContrato(contrato);
        locacoes.add(locacao);

        return locacao;
    }

    public double devolverVeiculo(Locacao locacao, LocalDate dataDevolucao, int kmFinal) {
        if (locacao == null) {
            throw new IllegalArgumentException("Locação é obrigatória.");
        }
        if (!locacao.encerrar(dataDevolucao, kmFinal)) {
            throw new IllegalStateException("A locação já está encerrada.");
        }

        return locacao.getValorFinal();
    }

    private Veiculo buscarVeiculoDisponivel(Categoria categoria) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.isDisponivel() && veiculo.getCategoria().equals(categoria)) {
                return veiculo;
            }
        }
        throw new IllegalStateException("Nenhum veículo disponível para a categoria: " + categoria.getNome());
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Categoria> getCategorias() {
        return categorias;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public List<Locacao> getLocacoes() {
        return locacoes;
    }
}

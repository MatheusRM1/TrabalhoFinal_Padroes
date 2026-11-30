package locacaoVeiculos.reserva;

import locacaoVeiculos.veiculo.Categoria;
import locacaoVeiculos.cliente.Cliente;
import locacaoVeiculos.financeiro.CalculoTarifa;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Reserva extends Observable {

    private final Cliente cliente;
    private final Categoria categoria;
    private final LocalDate inicio;
    private final LocalDate fim;
    private final CalculoTarifa estrategiaTarifa;
    private double valorEstimado;
    private EstadoReserva estado;
    private final List<EstadoReserva> memento = new ArrayList<>();

    public Reserva(
            Cliente cliente,
            Categoria categoria,
            LocalDate inicio,
            LocalDate fim,
            CalculoTarifa estrategiaTarifa
    ) {
        if ((inicio == null) || (fim == null) || fim.isBefore(inicio)) {
            throw new IllegalArgumentException("Periodo de reserva invalido.");
        }
        if (estrategiaTarifa == null) {
            throw new IllegalArgumentException("Tarifa é obrigatoria.");
        }

        this.cliente = cliente;
        this.categoria = categoria;
        this.inicio = inicio;
        this.fim = fim;
        this.estrategiaTarifa = estrategiaTarifa;
        definirEstado(ReservaPendente.getInstance());
        this.valorEstimado = calcularEstimativa();
        if (cliente != null) {
            this.addObserver(cliente);
        }
    }

    private void notificarObservadores(String mensagem) {
        setChanged();
        notifyObservers(mensagem);
    }

    public final double calcularEstimativa() {
        long diarias = Math.max(1, ChronoUnit.DAYS.between(inicio, fim));
        this.valorEstimado = estrategiaTarifa.calcular(diarias, categoria.getValorDiariaBase());
        return this.valorEstimado;
    }

    public boolean confirmar() {
        if (!estado.confirmar(this)) {
            return false;
        }
        notificarObservadores(
                "Reserva confirmada para " + inicio + " a " + fim
                        + " (estimativa: R$ " + valorEstimado + ")."
        );
        return true;
    }

    public boolean cancelar() {
        if (!estado.cancelar(this)) {
            return false;
        }
        notificarObservadores("Reserva cancelada.");
        return true;
    }

    public boolean podeGerarLocacao() {
        return estado.podeGerarLocacao();
    }

    void definirEstado(EstadoReserva novoEstado) {
        this.estado = novoEstado;
        this.memento.add(this.estado);
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.memento.get(indice);
    }

    public List<EstadoReserva> getEstados() {
        return this.memento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public LocalDate getFim() {
        return fim;
    }

    public double getValorEstimado() {
        return valorEstimado;
    }

    public EstadoReserva getEstado() {
        return estado;
    }
}
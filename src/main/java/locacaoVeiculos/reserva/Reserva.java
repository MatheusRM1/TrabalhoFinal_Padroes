package locacaoVeiculos.reserva;

import locacaoVeiculos.veiculo.Categoria;
import locacaoVeiculos.cliente.Cliente;
import locacaoVeiculos.financeiro.CalculoTarifa;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Observable;

public class Reserva extends Observable {

    private final Long id;
    private final Cliente cliente;
    private final Categoria categoria;
    private final LocalDate inicio;
    private final LocalDate fim;
    private final CalculoTarifa estrategiaTarifa;
    private double valorEstimado;
    private EstadoReserva estado;

    public Reserva(
            Long id,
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
            throw new IllegalArgumentException("Estrategia de tarifa é obrigatoria.");
        }

        this.id = id;
        this.cliente = cliente;
        this.categoria = categoria;
        this.inicio = inicio;
        this.fim = fim;
        this.estrategiaTarifa = estrategiaTarifa;
        this.estado = ReservaPendente.getInstance();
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
        long diarias = Math.max(1L, ChronoUnit.DAYS.between(inicio, fim));
        this.valorEstimado = estrategiaTarifa.calcular(diarias, categoria.getValorDiariaBase());
        return this.valorEstimado;
    }

    public boolean confirmar() {
        if (!estado.confirmar(this)) {
            return false;
        }
        notificarObservadores(
                String.format("Reserva #%d confirmada para %s a %s (estimativa: R$ %.2f).",
                        id, inicio, fim, valorEstimado)
        );
        return true;
    }

    public boolean cancelar() {
        if (!estado.cancelar(this)) {
            return false;
        }
        notificarObservadores(String.format("Reserva #%d cancelada.", id));
        return true;
    }

    public boolean podeGerarLocacao() {
        return estado.podeGerarLocacao();
    }

    void definirEstado(EstadoReserva novoEstado) {
        this.estado = novoEstado;
    }

    public Long getId() {
        return id;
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
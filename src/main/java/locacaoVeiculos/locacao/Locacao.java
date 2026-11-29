package locacaoVeiculos.locacao;

import locacaoVeiculos.veiculo.Veiculo;
import locacaoVeiculos.reserva.Reserva;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Observable;

public class Locacao extends Observable {

    private static final double multaDiaria = 1.20;
    private final int id;
    private final Reserva reserva;
    private final Veiculo veiculo;
    private final LocalDate dataRetirada;
    private final int kmInicial;
    private LocalDate dataDevolucao;
    private int kmFinal;
    private double valorFinal;
    private Contrato contrato;
    private EstadoLocacao estado;

    public Locacao(int id, Reserva reserva, Veiculo veiculo, LocalDate dataRetirada) {
        this.id = id;
        this.reserva = reserva;
        this.veiculo = veiculo;
        this.dataRetirada = dataRetirada;
        this.kmInicial = veiculo.getKm();
        this.valorFinal = reserva.getValorEstimado();
        this.estado = LocacaoAtiva.getInstance();
        this.veiculo.marcarIndisponivel();
        if (reserva != null && reserva.getCliente() != null) {
            this.addObserver(reserva.getCliente());
        }
    }

    private void notificarObservadores(String mensagem) {
        setChanged();
        notifyObservers(mensagem);
    }

    public void atribuirContrato(Contrato contrato) {
        this.contrato = contrato;
        notificarObservadores(
                "Locação #" + id + " iniciada com veículo " + veiculo.getModelo()
                        + " (" + veiculo.getPlaca() + "). Contrato " + contrato.getNumero() + " emitido."
        );
    }

    public boolean encerrar(LocalDate dataDevolucao, int kmFinal) {
        if (!estado.encerrar(this, dataDevolucao, kmFinal)) {
            return false;
        }
        notificarObservadores(
                "Locação #" + id + " encerrada em " + dataDevolucao + ". Valor final: R$ " + valorFinal + "."
        );
        return true;
    }

    public void registrarEncerramento(LocalDate dataDevolucao, int kmFinal) {
        this.veiculo.devolver(kmFinal);
        this.dataDevolucao = dataDevolucao;
        this.kmFinal = kmFinal;

        long diasAtraso = Math.max(0, ChronoUnit.DAYS.between(reserva.getFim(), dataDevolucao));
        if(diasAtraso > 0) {
            double acrescimoAtraso = diasAtraso
                * reserva.getCategoria().getValorDiariaBase()
                * multaDiaria;

            this.valorFinal = reserva.getValorEstimado() + acrescimoAtraso;
        }
        
        notificarObservadores(
                "Locação #" + id + " devolvida com atraso de " + diasAtraso + " dias."
        );
    }

    void definirEstado(EstadoLocacao novoEstado) {
        this.estado = novoEstado;
    }

    public int getId() {
        return id;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public int getKmInicial() {
        return kmInicial;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public int getKmFinal() {
        return kmFinal;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public EstadoLocacao getEstado() {
        return estado;
    }
}

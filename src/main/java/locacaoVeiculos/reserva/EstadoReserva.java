package locacaoVeiculos.reserva;

public abstract class EstadoReserva {

    public abstract String getNome();

    public boolean confirmar(Reserva reserva) {
        return false;
    }

    public boolean cancelar(Reserva reserva) {
        return false;
    }

    public boolean podeGerarLocacao() {
        return false;
    }
}
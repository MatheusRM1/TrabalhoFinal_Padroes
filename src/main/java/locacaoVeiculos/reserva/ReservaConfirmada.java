package locacaoVeiculos.reserva;

public class ReservaConfirmada extends EstadoReserva {

    private static final ReservaConfirmada instance = new ReservaConfirmada();

    private ReservaConfirmada() {
    }

    public static ReservaConfirmada getInstance() {
        return instance;
    }

    @Override
    public boolean cancelar(Reserva reserva) {
        reserva.definirEstado(ReservaCancelada.getInstance());
        return true;
    }

    @Override
    public boolean podeGerarLocacao() {
        return true;
    }

    @Override
    public String getNome() {
        return "Confirmada";
    }
}
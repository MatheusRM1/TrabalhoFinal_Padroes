package locacaoVeiculos.reserva;

public class ReservaPendente extends EstadoReserva {

    private static final ReservaPendente instance = new ReservaPendente();

    private ReservaPendente() {
    }

    public static ReservaPendente getInstance() {
        return instance;
    }

    @Override
    public boolean confirmar(Reserva reserva) {
        reserva.definirEstado(ReservaConfirmada.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(Reserva reserva) {
        reserva.definirEstado(ReservaCancelada.getInstance());
        return true;
    }

    @Override
    public String getNome() {
        return "Pendente";
    }
}

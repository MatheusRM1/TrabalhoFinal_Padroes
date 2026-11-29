package locacaoVeiculos.reserva;

public class ReservaCancelada extends EstadoReserva {

    private static final ReservaCancelada instance = new ReservaCancelada();

    private ReservaCancelada() {
    }

    public static ReservaCancelada getInstance() {
        return instance;
    }

    @Override
    public String getNome() {
        return "Cancelada";
    }
}
package locacaoVeiculos.pessoas;

import locacaoVeiculos.reserva.Reserva;

public abstract class Aprovador {

    private Aprovador aprovadorSuperior;

    public Aprovador(Aprovador aprovadorSuperior) {
        this.aprovadorSuperior = aprovadorSuperior;
    }

    public Aprovador getAprovadorSuperior() {
        return aprovadorSuperior;
    }

    public void setAprovadorSuperior(Aprovador aprovadorSuperior) {
        this.aprovadorSuperior = aprovadorSuperior;
    }

    public abstract double getLimiteAprovacao();

    public abstract String getDescricaoCargo();

    public String aprovarReserva(Reserva reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva é obrigatória.");
        }
        if (reserva.getValorEstimado() <= getLimiteAprovacao()) {
            return getDescricaoCargo();
        }
        if (aprovadorSuperior != null) {
            return aprovadorSuperior.aprovarReserva(reserva);
        }
        return "Sem aprovação";
    }
}

package locacaoVeiculos.financeiro;

public abstract class TarifaDecorator implements CalculoTarifa {

    private final CalculoTarifa tarifa;

    public TarifaDecorator(CalculoTarifa tarifa) {
        if (tarifa == null) {
            throw new IllegalArgumentException("Tarifa base é obrigatória.");
        }
        this.tarifa = tarifa;
    }

    public abstract double getValorDiarioAdicional();

    @Override
    public double calcular(long diarias, double valorDiariaBase) {
        return tarifa.calcular(diarias, valorDiariaBase) + (diarias * getValorDiarioAdicional());
    }
}

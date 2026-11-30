package locacaoVeiculos.financeiro;

public class AdicionalGps extends TarifaDecorator {

    public AdicionalGps(CalculoTarifa tarifa) {
        super(tarifa);
    }

    @Override
    public double getValorDiarioAdicional() {
        return 15.0;
    }
}

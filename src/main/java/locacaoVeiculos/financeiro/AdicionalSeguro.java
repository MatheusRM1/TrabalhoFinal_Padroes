package locacaoVeiculos.financeiro;

public class AdicionalSeguro extends TarifaDecorator {

    public AdicionalSeguro(CalculoTarifa tarifa) {
        super(tarifa);
    }

    @Override
    public double getValorDiarioAdicional() {
        return 30.0;
    }
}

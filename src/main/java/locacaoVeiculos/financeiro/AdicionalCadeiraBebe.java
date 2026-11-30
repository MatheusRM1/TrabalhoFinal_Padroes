package locacaoVeiculos.financeiro;

public class AdicionalCadeiraBebe extends TarifaDecorator {

    public AdicionalCadeiraBebe(CalculoTarifa tarifa) {
        super(tarifa);
    }

    @Override
    public double getValorDiarioAdicional() {
        return 20.0;
    }
}

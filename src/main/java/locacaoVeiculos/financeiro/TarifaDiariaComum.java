package locacaoVeiculos.financeiro;

public class TarifaDiariaComum implements CalculoTarifa {

    @Override
    public double calcular(long diarias, double valorDiariaBase) {
        return diarias * valorDiariaBase;
    }
}

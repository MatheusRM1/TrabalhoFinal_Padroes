package locacaoVeiculos.financeiro;

public class TarifaSemanalComDesconto implements CalculoTarifa {

    @Override
    public double calcular(long diarias, double valorDiariaBase) {
        double subtotal = diarias * valorDiariaBase;
        if (diarias >= 7) {
            return subtotal * 0.15;
        }
        return subtotal;
    }
}
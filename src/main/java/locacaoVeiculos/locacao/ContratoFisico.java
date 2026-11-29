package locacaoVeiculos.locacao;

public class ContratoFisico extends Contrato {

    private String localRetirada = "Balcão Principal";

    public ContratoFisico() {
    }

    public ContratoFisico(String numero, Locacao locacao, double valor, String localRetirada) {
        super(numero, locacao, valor);
        this.localRetirada = localRetirada;
    }

    public void setLocalRetirada(String localRetirada) {
        this.localRetirada = localRetirada;
    }

    @Override
    protected String gerarClausulasEspecificas() {
        return "Via impressa assinada presencialmente no balcão ("
                + localRetirada + ").";
    }

    public String getLocalRetirada() {
        return localRetirada;
    }
}
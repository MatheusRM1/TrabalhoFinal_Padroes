package locacaoVeiculos.pessoas;

public class GerenteRegional extends Aprovador {

    public GerenteRegional(Aprovador superior) {
        super(superior);
    }

    @Override
    public double getLimiteAprovacao() {
        return 5000.0;
    }

    @Override
    public String getDescricaoCargo() {
        return "Gerente";
    }
}

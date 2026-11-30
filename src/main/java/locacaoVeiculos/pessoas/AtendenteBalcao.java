package locacaoVeiculos.pessoas;

public class AtendenteBalcao extends Aprovador {

    public AtendenteBalcao(Aprovador superior) {
        super(superior);
    }

    @Override
    public double getLimiteAprovacao() {
        return 500.0;
    }

    @Override
    public String getDescricaoCargo() {
        return "Atendente";
    }
}

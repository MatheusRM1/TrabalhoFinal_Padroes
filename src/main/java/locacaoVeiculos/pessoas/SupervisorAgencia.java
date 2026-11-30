package locacaoVeiculos.pessoas;

public class SupervisorAgencia extends Aprovador {

    public SupervisorAgencia(Aprovador superior) {
        super(superior);
    }

    @Override
    public double getLimiteAprovacao() {
        return 1500.0;
    }

    @Override
    public String getDescricaoCargo() {
        return "Supervisor";
    }
}

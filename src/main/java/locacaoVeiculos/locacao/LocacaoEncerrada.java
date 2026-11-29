package locacaoVeiculos.locacao;

public class LocacaoEncerrada extends EstadoLocacao {

    private static final LocacaoEncerrada instance = new LocacaoEncerrada();

    private LocacaoEncerrada() {
    }

    public static LocacaoEncerrada getInstance() {
        return instance;
    }

    @Override
    public String getNome() {
        return "Encerrada";
    }
}
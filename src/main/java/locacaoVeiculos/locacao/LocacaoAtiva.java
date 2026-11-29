package locacaoVeiculos.locacao;

import java.time.LocalDate;

public class LocacaoAtiva extends EstadoLocacao {

    private static final LocacaoAtiva instance = new LocacaoAtiva();

    private LocacaoAtiva() {
    }

    public static LocacaoAtiva getInstance() {
        return instance;
    }

    @Override
    public boolean encerrar(Locacao locacao, LocalDate dataDevolucao, int kmFinal) {
        if (dataDevolucao == null || dataDevolucao.isBefore(locacao.getDataRetirada())) {
            throw new IllegalArgumentException("Data de devolução não pode ser anterior à retirada.");
        }

        locacao.registrarEncerramento(dataDevolucao, kmFinal);
        locacao.definirEstado(LocacaoEncerrada.getInstance());
        return true;
    }

    @Override
    public String getNome() {
        return "Ativa";
    }
}
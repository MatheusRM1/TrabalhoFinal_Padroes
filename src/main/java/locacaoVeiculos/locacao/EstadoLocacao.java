package locacaoVeiculos.locacao;

import java.time.LocalDate;

public abstract class EstadoLocacao {

    public abstract String getNome();

    public boolean encerrar(Locacao locacao, LocalDate dataDevolucao, int kmFinal) {
        return false;
    }
}

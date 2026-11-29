package locacaoVeiculos.veiculo;

public class Categoria {

    private final String nome;
    private final double valorDiariaBase;

    public Categoria(String nome, double valorDiariaBase) {
        this.nome = nome;
        this.valorDiariaBase = valorDiariaBase;
    }

    public String getNome() {
        return nome;
    }

    public double getValorDiariaBase() {
        return valorDiariaBase;
    }
}
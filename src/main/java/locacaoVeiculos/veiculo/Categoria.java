package locacaoVeiculos.veiculo;

public class Categoria {

    private final int id;
    private final String nome;
    private final double valorDiariaBase;

    public Categoria(int id, String nome, double valorDiariaBase) {
        this.id = id;
        this.nome = nome;
        this.valorDiariaBase = valorDiariaBase;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getValorDiariaBase() {
        return valorDiariaBase;
    }
}
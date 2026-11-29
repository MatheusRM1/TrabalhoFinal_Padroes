package locacaoVeiculos.veiculo;

public class Categoria {

    private final Long id;
    private final String nome;
    private final double valorDiariaBase;

    public Categoria(Long id, String nome, double valorDiariaBase) {
        this.id = id;
        this.nome = nome;
        this.valorDiariaBase = valorDiariaBase;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getValorDiariaBase() {
        return valorDiariaBase;
    }
}
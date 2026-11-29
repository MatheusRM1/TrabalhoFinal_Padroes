package locacaoVeiculos.veiculo;

public class Veiculo {

    private final String placa;
    private final String modelo;
    private final Categoria categoria;
    private int km;
    private boolean disponivel;

    public Veiculo(String placa, String modelo, Categoria categoria, int km) {
        this.placa = placa;
        this.modelo = modelo;
        this.categoria = categoria;
        this.km = km;
        this.disponivel = true;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public int getKm() {
        return km;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void marcarIndisponivel() {
        this.disponivel = false;
    }

    public void devolver(int novoKm) {
        if (novoKm < this.km) {
            throw new IllegalArgumentException("Quilometragem final não pode ser menor que a atual.");
        }
        this.km = novoKm;
        this.disponivel = true;
    }
}

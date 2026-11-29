package locacaoVeiculos.locacao;

public abstract class Contrato {

    private String numero;
    private Locacao locacao;
    private double valor;

    protected Contrato() {
    }

    protected Contrato(String numero, Locacao locacao, double valor) {
        this.numero = numero;
        this.locacao = locacao;
        this.valor = valor;
    }

    public void configurar(String numero, Locacao locacao, double valor) {
        this.numero = numero;
        this.locacao = locacao;
        this.valor = valor;
    }

    public final String gerarConteudo() {
        return montarCabecalho()
                + "\n"
                + gerarClausulasEspecificas()
                + "\n"
                + montarRodape();
    }

    protected String montarCabecalho() {
        String clienteNome = locacao.getReserva().getCliente().getNome();
        String veiculoPlaca = locacao.getVeiculo().getPlaca();
        return "Contrato Nº " + numero
                + "  Cliente: " + clienteNome
                + "  Veículo: " + veiculoPlaca
                + "  Retirada: " + locacao.getDataRetirada();
    }

    protected abstract String gerarClausulasEspecificas();

    protected String montarRodape() {
        return "Valor : R$ " + valor + " | Status inicial: " + locacao.getEstado().getNome();
    }

    public String getNumero() {
        return numero;
    }

    public Locacao getLocacao() {
        return locacao;
    }

    public double getValorAcordado() {
        return valor;
    }
}

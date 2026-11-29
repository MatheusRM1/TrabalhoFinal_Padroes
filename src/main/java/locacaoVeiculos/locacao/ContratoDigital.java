package locacaoVeiculos.locacao;

public class ContratoDigital extends Contrato {

    private String canalEnvio = "E-mail";

    public ContratoDigital() {
    }

    public ContratoDigital(String numero, Locacao locacao, double valor, String canalEnvio) {
        super(numero, locacao, valor);
        this.canalEnvio = canalEnvio;
    }

    public void setCanalEnvio(String canalEnvio) {
        this.canalEnvio = canalEnvio;
    }

    @Override
    protected String gerarClausulasEspecificas() {
        return "Formalizacao eletronica enviada via "
                + canalEnvio + " com aceite registrado.";
    }

    public String getCanalEnvio() {
        return canalEnvio;
    }
}
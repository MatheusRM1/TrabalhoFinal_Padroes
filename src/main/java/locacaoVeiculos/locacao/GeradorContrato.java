package locacaoVeiculos.locacao;

public class GeradorContrato {

    public static Contrato obterContrato(String tipo) {
        Class<?> classe = null;
        Object objeto = null;
        try {
            classe = Class.forName("locacaoVeiculos.locacao.Contrato" + tipo);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Contrato inexistente");
        }
        if (!(objeto instanceof Contrato)) {
            throw new IllegalArgumentException("Contrato inválido");
        }
        return (Contrato) objeto;
    }
}

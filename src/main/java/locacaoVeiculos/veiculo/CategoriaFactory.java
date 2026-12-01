package locacaoVeiculos.veiculo;

import java.util.HashMap;
import java.util.Map;

public class CategoriaFactory {

    private static final Map<String, Categoria> categorias = new HashMap<>();

    public static Categoria getCategoria(String nome, double valorDiariaBase) {
        Categoria categoria = categorias.get(nome);
        if (categoria == null) {
            categoria = new Categoria(nome, valorDiariaBase);
            categorias.put(nome, categoria);
        }
        return categoria;
    }

    public static int getTotalCategorias() {
        return categorias.size();
    }

    public static void limpar() {
        categorias.clear();
    }
}

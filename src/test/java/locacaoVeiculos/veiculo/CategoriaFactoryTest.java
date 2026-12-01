package locacaoVeiculos.veiculo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class CategoriaFactoryTest {

    @BeforeEach
    void limpar(){
        CategoriaFactory.limpar();
    }

    @Test
    void deveRetornarTotalCategorias() {
        CategoriaFactory.getCategoria("Compacto", 100.0);
        CategoriaFactory.getCategoria("Compacto", 100.0);
        CategoriaFactory.getCategoria("Compacto", 100.0);
        CategoriaFactory.getCategoria("SUV", 200.0);

        assertEquals(2, CategoriaFactory.getTotalCategorias());
    }
}

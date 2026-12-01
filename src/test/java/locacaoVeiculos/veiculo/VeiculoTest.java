package locacaoVeiculos.veiculo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VeiculoTest {

    @Test
    void deveClonarVeiculoComNovaPlaca() throws CloneNotSupportedException {
        Categoria categoria = CategoriaFactory.getCategoria("Compacto", 100.0);
        Veiculo original = new Veiculo("AAA-1111", "HB20", categoria, 10000);

        Veiculo clone = original.clone("BBB-2222");

        assertEquals("AAA-1111", original.getPlaca());
        assertEquals("BBB-2222", clone.getPlaca());
        assertEquals("HB20", clone.getModelo());
        assertEquals(categoria, clone.getCategoria());
        assertEquals(10000, clone.getKm());
    }

    @Test
    void naoDeveClonarVeiculoComPlacaNula() throws CloneNotSupportedException {
        Categoria categoria = CategoriaFactory.getCategoria("Compacto", 100.0);
        Veiculo original = new Veiculo("AAA-1111", "HB20", categoria, 10000);

        try {
            original.clone(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nova placa inválida.", e.getMessage());
        }
    }

    @Test
    void naoDeveClonarVeiculoComPlacaIgual() throws CloneNotSupportedException {
        Categoria categoria = CategoriaFactory.getCategoria("Compacto", 100.0);
        Veiculo original = new Veiculo("AAA-1111", "HB20", categoria, 10000);

        try {
            original.clone("AAA-1111");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nova placa inválida.", e.getMessage());
        }
    }
}

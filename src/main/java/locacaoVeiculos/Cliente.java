package locacaoVeiculos;

public class Cliente {

    private final Long id;
    private final String nome;
    private final String documento;
    private final String email;

    public Cliente(Long id, String nome, String documento, String email) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDocumento() {
        return documento;
    }

    public String getEmail() {
        return email;
    }
}
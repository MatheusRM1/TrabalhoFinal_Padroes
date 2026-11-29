package locacaoVeiculos.cliente;

import java.util.Observable;
import java.util.Observer;

public class Cliente implements Observer {

    private final int id;
    private final String nome;
    private final String documento;
    private final String email;
    private String ultimaNotificacao;

    public Cliente(int id, String nome, String documento, String email) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.email = email;
    }

    @Override
    public void update(Observable observable, Object arg) {
        String mensagem = arg != null ? arg.toString() : observable.toString();
        this.ultimaNotificacao = this.nome + " (" + this.email + "): " + mensagem;
    }

    public String getUltimaNotificacao() {
        return ultimaNotificacao;
    }

    public int getId() {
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
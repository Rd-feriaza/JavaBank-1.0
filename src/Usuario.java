import java.util.Objects;

public class Usuario {
    private final String username;
    private final String senha;
    private final Conta conta;

    public Usuario(String username, String senha, Conta conta) {
        this.username = username;
        this.senha = senha;
        this.conta = conta;
    }

    public String getUsername() {
        return username;
    }
    public Conta getConta() { return conta; }

    public boolean autenticar(String senhaDigitada) {
        return Objects.equals(senha, senhaDigitada);
    }
}

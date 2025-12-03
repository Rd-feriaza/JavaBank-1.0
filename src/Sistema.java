import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Sistema {

    private static final String USUARIO_PADRAO = "admin";
    private static final String SENHA_PADRAO = "1234";

    private static final BigDecimal LIMITE_DIARIO = new BigDecimal("1000.00");

    private Usuario usuarioPadrao;
    private Usuario usuarioLogado = null;
    private final Scanner scanner = new Scanner(System.in);

    public void inicializarDemo() {

        Conta contaDemo = new Conta(0, new BigDecimal("500.00"), LIMITE_DIARIO);

        this.usuarioPadrao = new Usuario(USUARIO_PADRAO, SENHA_PADRAO, contaDemo);
        this.usuarioLogado = usuarioPadrao;
    }

    public void logar() {
        System.out.println(" JavaBank ");

        while (true) {
            System.out.print("Usuário: ");
            String usuario = scanner.nextLine().trim();
            System.out.print("Senha: ");
            String senha = scanner.nextLine().trim();

            if (usuarioPadrao.getUsername().equals(usuario)
                    && usuarioPadrao.autenticar(senha)) {

                usuarioLogado = usuarioPadrao;
                System.out.println("Login realizado com sucesso!");
                menu();
                return;

            } else {
                System.out.println("Usuário ou senha incorretos. Tente novamente.");
            }
        }
    }

    public void menu() {
        while (true) {
            System.out.println("\n MENU - Usuário: " + usuarioLogado.getUsername());
            System.out.println("Conta número: " + usuarioLogado.getConta().getNumero());
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Extrato");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    executarDeposito();
                    break;
                case "2":
                    executarSaque();
                    break;
                case "3":
                    executarExtrato();
                    break;
                case "4":
                    System.out.println("Obrigado por usar o JavaBank. Até logo!");
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    public void executarDeposito() {
        System.out.print("Valor a depositar (ex: 100.50): ");
        try {
            BigDecimal valor = new BigDecimal(scanner.nextLine().trim());

            boolean ok = usuarioLogado.getConta().depositar(valor);

            if (ok) {
                System.out.println("Depósito realizado com sucesso. Novo saldo: R$ " +
                        usuarioLogado.getConta().getSaldo().setScale(2, RoundingMode.HALF_UP));
            } else {
                System.out.println("Falha no depósito. Verifique o valor (não pode ser negativo ou zero).");
            }

        } catch (NumberFormatException ex) {
            System.out.println("Valor inválido. Use formato numérico (ex: 100.50).");
        }
    }

    public void executarSaque() {
        System.out.print("Valor a sacar (ex: 50.00): ");
        try {
            BigDecimal valor = new BigDecimal(scanner.nextLine().trim());

            boolean ok = usuarioLogado.getConta().sacar(valor);

            if (ok) {
                System.out.println("Saque realizado com sucesso. Novo saldo: R$ " +
                        usuarioLogado.getConta().getSaldo().setScale(2, RoundingMode.HALF_UP));
            } else {
                System.out.println("Saque recusado. Verifique se o valor é positivo, se há saldo suficiente ou se excede o limite diário.");
            }

        } catch (NumberFormatException ex) {
            System.out.println("Valor inválido. Use formato numérico (ex: 50.00).");
        }
    }

    public void executarExtrato() {
        usuarioLogado.getConta().gerarExtrato();
    }
}

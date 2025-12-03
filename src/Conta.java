import java.math.BigDecimal;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public class Conta {
    private final int numero;
    private BigDecimal saldo;
    private final List<Operacao> historico;


    private final BigDecimal limiteDiario;
    private BigDecimal saqueHoje;
    private LocalDate dataUltimoSaque;

    public Conta(int numero, BigDecimal saldoInicial, BigDecimal limiteDiario) {
        this.numero = numero;
        this.saldo = saldoInicial;
        this.historico = new ArrayList<>();
        this.limiteDiario = limiteDiario;
        this.saqueHoje = BigDecimal.ZERO;
        this.dataUltimoSaque = LocalDate.now().minusDays(1);
    }

    public int getNumero() {
        return numero;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public List<Operacao> getHistorico() {
        return historico;
    }

    public synchronized boolean depositar(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        saldo = saldo.add(valor);
        adicionarOperacao(new Operacao("DEPÓSITO", valor));
        return true;
    }

    public synchronized boolean sacar(BigDecimal valor) {
        LocalDate hoje = LocalDate.now();
        if (!hoje.equals(dataUltimoSaque)) {
            saqueHoje = BigDecimal.ZERO;
            dataUltimoSaque = hoje;
        }


        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        if (valor.compareTo(saldo) > 0) {
            return false;
        }


        if (saqueHoje.add(valor).compareTo(limiteDiario) > 0) {
            return false;
        }

        saldo = saldo.subtract(valor);
        saqueHoje = saqueHoje.add(valor);
        adicionarOperacao(new Operacao("SAQUE", valor));
        return true;
    }

    public void adicionarOperacao(Operacao op) {
        historico.add(op);
    }

    public void gerarExtrato() {
        System.out.println(" EXTRATO - Conta " + getNumero() );
        if (historico.isEmpty()) {
            System.out.println("Nenhuma operação registrada.");
        } else {
            for (Operacao op : getHistorico()) {
                System.out.println(op);
            }
        }
        System.out.println("SALDO ATUAL: R$ " + saldo.setScale(2, java.math.RoundingMode.HALF_UP));
    }
}

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Operacao {
    private final String tipo;
    private final java.math.BigDecimal valor;
    private final LocalDateTime dataHora;

    public Operacao(String tipo, java.math.BigDecimal valor) {
        this.tipo = tipo;
        this.valor = valor;
        this.dataHora = LocalDateTime.now();
    }

    public String getTipo() {
        return tipo;
    }
    public java.math.BigDecimal getValor() {
        return valor;
    }
    public LocalDateTime getDataHora() {
        return dataHora;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("%s | %s | R$ %s",
                getDataHora().format(fmt),
                getTipo(), getValor().setScale(2, java.math.RoundingMode.HALF_UP));
    }
}
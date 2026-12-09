package pagamentos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

class Credito implements FormaPagamento {
    private static final BigDecimal CENTAVO = new BigDecimal("0.01");

    @Override
    public List<BigDecimal> calcularParcelas(BigDecimal valor, int quantidade) {
        if (quantidade < 1 || quantidade > 12) {
            throw new IllegalArgumentException("Escolha de 1 a 12 parcelas para o crédito.");
        }

        BigDecimal divisor = BigDecimal.valueOf(quantidade);
        BigDecimal base = valor.divide(divisor, 2, RoundingMode.DOWN);
        if (base.signum() == 0) {
            throw new IllegalArgumentException("Cada parcela precisa ter pelo menos um centavo.");
        }

        // Distribui a sobra de um em um centavo nas primeiras parcelas.
        BigDecimal sobra = valor.subtract(base.multiply(divisor));
        int centavosExtras = sobra.movePointRight(2).intValueExact();
        List<BigDecimal> parcelas = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            parcelas.add(i < centavosExtras ? base.add(CENTAVO) : base);
        }
        return parcelas;
    }
}

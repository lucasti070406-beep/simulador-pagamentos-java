package pagamentos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

class Pix implements FormaPagamento {
    private static final BigDecimal DESCONTO = new BigDecimal("0.05");

    @Override
    public List<BigDecimal> calcularParcelas(BigDecimal valor, int quantidade) {
        if (quantidade != 1) {
            throw new IllegalArgumentException("O Pix aceita apenas uma parcela.");
        }
        BigDecimal total = valor.subtract(valor.multiply(DESCONTO));
        return List.of(total.setScale(2, RoundingMode.HALF_UP));
    }
}

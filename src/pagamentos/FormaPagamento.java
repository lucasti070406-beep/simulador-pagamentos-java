package pagamentos;

import java.math.BigDecimal;
import java.util.List;

interface FormaPagamento {
    List<BigDecimal> calcularParcelas(BigDecimal valor, int quantidade);
}

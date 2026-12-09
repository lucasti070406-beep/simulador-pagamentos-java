package pagamentos;

import java.math.BigDecimal;

public class PagamentoFacade {
    public Comprovante simular(String forma, BigDecimal valor, int quantidade) {
        if (valor == null || valor.signum() <= 0 || valor.scale() > 2) {
            throw new IllegalArgumentException("Use um valor positivo com até duas casas decimais.");
        }
        if (forma == null) {
            throw new IllegalArgumentException("Informe a forma de pagamento.");
        }
        FormaPagamento estrategia = switch (forma) {
            case "pix" -> new Pix();
            case "credito" -> new Credito();
            default -> throw new IllegalArgumentException("Forma de pagamento inválida. Use pix ou credito.");
        };

        BigDecimal original = valor.setScale(2);
        return new Comprovante(forma, original, estrategia.calcularParcelas(original, quantidade));
    }
}

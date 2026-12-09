package pagamentos;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public record Comprovante(String forma, BigDecimal original, List<BigDecimal> parcelas) {
    public Comprovante {
        parcelas = List.copyOf(parcelas);
    }

    public BigDecimal total() {
        return parcelas.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public String formatar() {
        NumberFormat reais = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        String nome = forma.equals("pix") ? "Pix" : "Crédito";
        BigDecimal total = total();
        StringBuilder texto = new StringBuilder("Simulação de pagamento via ").append(nome);
        texto.append("\nValor original: ").append(reais.format(original));
        texto.append("\nDesconto: ").append(reais.format(original.subtract(total)));
        texto.append("\nTotal: ").append(reais.format(total));
        for (int i = 0; i < parcelas.size(); i++) {
            texto.append("\nParcela ").append(i + 1).append(": ").append(reais.format(parcelas.get(i)));
        }
        return texto.toString();
    }
}

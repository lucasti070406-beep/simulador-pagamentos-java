package pagamentos;

import java.math.BigDecimal;
import java.util.List;

public class PagamentoTeste {
    private static final PagamentoFacade SIMULADOR = new PagamentoFacade();

    public static void main(String[] args) {
        conferir("pix", "100", 1, "95.00");
        conferir("pix", "10.10", 1, "9.60");
        conferir("credito", "100.00", 3, "33.34", "33.33", "33.33");
        conferir("credito", "0.05", 3, "0.02", "0.02", "0.01");
        conferir("credito", "18.60", 2, "9.30", "9.30");
        rejeitar("credito", "0.01", 2);
        rejeitar("credito", "10", 0);
        rejeitar("credito", "10", 13);
        rejeitar("pix", "20", 2);
        rejeitar("pix", "0", 1);
        rejeitar("credito", "-1", 1);
        rejeitar("pix", "1.001", 1);
        rejeitar("boleto", "30", 1);

        for (int quantidade = 1; quantidade <= 12; quantidade++) {
            var valor = new BigDecimal("119.99");
            var resultado = SIMULADOR.simular("credito", valor, quantidade);
            if (resultado.parcelas().size() != quantidade || !resultado.total().equals(valor)) {
                throw new AssertionError("Falha ao dividir em " + quantidade + " parcelas");
            }
        }
        System.out.println("Todos os testes passaram.");
    }

    private static void conferir(String forma, String valor, int quantidade, String... esperadas) {
        var resultado = SIMULADOR.simular(forma, new BigDecimal(valor), quantidade);
        List<BigDecimal> parcelas = List.of(esperadas).stream().map(BigDecimal::new).toList();
        if (!resultado.parcelas().equals(parcelas)) {
            throw new AssertionError("Esperado " + parcelas + ", recebido " + resultado.parcelas());
        }
    }

    private static void rejeitar(String forma, String valor, int quantidade) {
        try {
            SIMULADOR.simular(forma, new BigDecimal(valor), quantidade);
        } catch (IllegalArgumentException esperado) {
            return;
        }
        throw new AssertionError("Aceitou entrada inválida: " + forma + " " + valor + " " + quantidade);
    }
}

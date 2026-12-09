package pagamentos;

import java.math.BigDecimal;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        if (args.length < 2 || args.length > 3) {
            System.err.println("Uso: java -cp out pagamentos.Main <pix|credito> <valor> [parcelas]");
            System.exit(1);
        }

        try {
            String forma = args[0].toLowerCase(Locale.ROOT);
            if (!args[1].matches("[0-9]+([.,][0-9]{1,2})?")) {
                throw new IllegalArgumentException("Informe um valor como 100 ou 100,50.");
            }
            BigDecimal valor = new BigDecimal(args[1].replace(',', '.'));
            int parcelas = args.length == 3 ? Integer.parseInt(args[2]) : 1;
            var simulador = new PagamentoFacade();
            var comprovante = simulador.simular(forma, valor, parcelas);
            System.out.println(comprovante.formatar());
        } catch (NumberFormatException e) {
            System.err.println("Informe a quantidade de parcelas como número inteiro.");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}

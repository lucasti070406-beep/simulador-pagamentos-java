# Simulador de pagamentos em Java

Quanto fica uma compra de R$ 100,00 no Pix ou em três vezes no cartão? O simulador roda no terminal e mostra o desconto, o total e o valor de cada parcela. As regras são fictícias e os cálculos usam `BigDecimal`.

| Opção | Regra da simulação | Exemplo para R$ 100,00 |
| --- | --- | --- |
| Pix | 5% de desconto à vista | R$ 95,00 |
| Crédito | De 1 a 12 parcelas sem juros | R$ 33,34 + R$ 33,33 + R$ 33,33 em 3 vezes |

## Como executar

Use o JDK 17 ou superior. Na pasta do projeto, compile o código e execute os dois exemplos.

```sh
javac -encoding UTF-8 -d out src/pagamentos/*.java
java -cp out pagamentos.Main pix 100,00
java -cp out pagamentos.Main credito 100 3
```

O primeiro argumento é a forma de pagamento e o segundo é o valor. Use ponto ou vírgula para os centavos, sem separador de milhar. O terceiro argumento é opcional e vale 1 por padrão.

A simulação de crédito acima imprime

```text
Simulação de pagamento via Crédito
Valor original: R$ 100,00
Desconto: R$ 0,00
Total: R$ 100,00
Parcela 1: R$ 33,34
Parcela 2: R$ 33,33
Parcela 3: R$ 33,33
```

Se a divisão deixar uma sobra, as primeiras parcelas recebem um centavo a mais até completar o total. Cada parcela precisa valer pelo menos R$ 0,01. No Pix, o valor final é arredondado para duas casas decimais com `HALF_UP`.

## Onde entram os padrões de projeto

- **Strategy** — [FormaPagamento](src/pagamentos/FormaPagamento.java) define o cálculo das parcelas. [Pix](src/pagamentos/Pix.java) aplica o desconto e [Credito](src/pagamentos/Credito.java) distribui os centavos. Cada regra pode mudar independentemente da outra.
- **Facade** — [PagamentoFacade](src/pagamentos/PagamentoFacade.java) recebe os dados, valida o valor, escolhe a estratégia e cria um [Comprovante](src/pagamentos/Comprovante.java). O [Main](src/pagamentos/Main.java) só precisa ler a entrada, chamar `simular` e exibir o resultado.

## Testes

```sh
javac -encoding UTF-8 -d out src/pagamentos/*.java test/pagamentos/*.java
java -cp out pagamentos.PagamentoTeste
```

Os [testes](test/pagamentos/PagamentoTeste.java) verificam desconto e arredondamento, divisão com e sem sobra, entradas inválidas e a soma das parcelas para cada quantidade de 1 a 12. Em caso de sucesso, o programa imprime `Todos os testes passaram.`

Projeto do desafio **Design Patterns com Java** do bootcamp Itaú na DIO.

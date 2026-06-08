package Strategy;

import java.util.Scanner;

public class MainStrategy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

        carrinho.adicionarItem(200.00);

        System.out.println("--- SISTEMA DE VENDAS (STRATEGY) ---");
        System.out.println("Valor total das compras: R$ 200,00");
        System.out.println("------------------------------------");
        System.out.println("Escolha a forma de pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - Cartão de Crédito");
        System.out.println("3 - Dinheiro (Espécie)");
        System.out.print("Digite a opção desejada: ");

        int opcao = scanner.nextInt();
        scanner.nextLine(); // Limpa o buffer do teclado

        EstrategiaPagamento estrategiaEscolhida = null;

        switch (opcao) {
            case 1:
                estrategiaEscolhida = new PagamentoPix();
                break;
            case 2:
                System.out.print("Digite o nome do titular do cartão: ");
                String nome = scanner.nextLine();
                System.out.print("Digite o número do cartão: ");
                String numero = scanner.nextLine();
                System.out.print("Digite o código de segurança (CVC): ");
                String cvc = scanner.nextLine(); // Capturando o CVC

                // Passando os 3 parâmetros agora
                estrategiaEscolhida = new PagamentoCartao(nome, numero, cvc);
                break;
            case 3:
                estrategiaEscolhida = new PagamentoDinheiro();
                break;
            default:
                System.out.println("Opção inválida! Pagamento cancelado.");
                break;
        }

        if (estrategiaEscolhida != null) {
            System.out.println("\n--- PROCESSANDO PAGAMENTO VIA PADRÃO STRATEGY ---");
            carrinho.realizarPagamento(estrategiaEscolhida);
        }

        scanner.close();
    }
}
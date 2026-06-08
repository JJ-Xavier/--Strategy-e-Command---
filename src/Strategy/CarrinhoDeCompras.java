package Strategy;

import Strategy.EstrategiaPagamento;

public class CarrinhoDeCompras {
    private double total;

    public void adicionarItem(double preco) {
        this.total += preco;
    }

    // O segredo do Strategy está aqui: o método recebe a INTERFACE.
    // O carrinho não tem nenhum "if/else" para adivinhar a forma de pagamento.
    public void realizarPagamento(EstrategiaPagamento estrategia) {
        if (total == 0) {
            System.out.println("O carrinho está vazio!");
            return;
        }
        // Delega a execução para a estratégia que foi passada por parâmetro
        estrategia.pagar(total);
    }
}
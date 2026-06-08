package Strategy;

public class PagamentoDinheiro implements EstrategiaPagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de R$" + valor + " recebido em Dinheiro espécie.");
        System.out.println("-> Abrindo gaveta do caixa... Registrar venda.");
    }
}
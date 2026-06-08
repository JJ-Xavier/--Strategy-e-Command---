package Strategy;

public class PagamentoCartao implements EstrategiaPagamento {
    private String nomeTitular;
    private String numeroCartao;
    private String cvc;

    public PagamentoCartao(String nomeTitular, String numeroCartao, String cvc) {
        this.nomeTitular = nomeTitular;
        this.numeroCartao = numeroCartao;
        this.cvc = cvc;
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de R$" + valor + " cobrado no cartão de " + nomeTitular);
        System.out.println("-> Verificando código de segurança (CVC: " + cvc + ")...");
        System.out.println("-> Transação autorizada pela operadora do cartão.");
    }
}
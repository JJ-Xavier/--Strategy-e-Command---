package Strategy;

public class PagamentoPix implements EstrategiaPagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado com sucesso via PIX.");
        System.out.println("-> Gerando QR Code...");
    }
}
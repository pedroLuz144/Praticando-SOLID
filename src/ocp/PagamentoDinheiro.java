package ocp;

public class PagamentoDinheiro implements FormaPagamento {
    public void pagar(double valor) {
        System.out.println("Pagamento de R$ " + valor + " realizado em dinheiro.");
    }
}

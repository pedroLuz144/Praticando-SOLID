package srp;

public class PedidoDisplay {
    public void exibir(Pedido pedido) {
        System.out.println("=== srp.Pedido #" + pedido.getId() + " ===");
        for (String item : pedido.getItens()) {
            System.out.println("- " + item);
        }
        System.out.println("Total: R$ " + pedido.getTotal());
    }
}

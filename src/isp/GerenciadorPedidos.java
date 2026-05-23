package isp;

import srp.Pedido;

public class GerenciadorPedidos implements IGerenciadorPedidos {
    public void criarPedido(Pedido pedido) {
        System.out.println("srp.Pedido #" + pedido.getId() + " criado.");
    }

    public void cancelarPedido(int id) {
        System.out.println("srp.Pedido #" + id + " cancelado.");
    }
}

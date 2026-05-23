package isp;

import srp.Pedido;

public interface IGerenciadorPedidos {
    void criarPedido(Pedido pedido);
    void cancelarPedido(int id);
}

package dip;

import srp.Pedido;

public class SistemaDelivery {
    private INotificador notificador;

    public SistemaDelivery(INotificador notificador) {
        this.notificador = notificador;
    }

    public void processarPedido(Pedido pedido) {
        System.out.println("Processando pedido #" + pedido.getId());
        notificador.notificar("Seu pedido #" + pedido.getId() + " está sendo processado!");
    }
}

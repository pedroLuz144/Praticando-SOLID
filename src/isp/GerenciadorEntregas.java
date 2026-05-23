package isp;

public class GerenciadorEntregas implements IGerenciadorEntregas {
    public void agendarEntrega(int idPedido) {
        System.out.println("Entrega do pedido #" + idPedido + " agendada.");
    }

    public void rastrearEntrega(int idPedido) {
        System.out.println("Rastreando entrega do pedido #" + idPedido + ".");
    }
}

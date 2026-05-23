package dip;

public class NotificadorSMS implements INotificador {
    public void notificar(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }
}

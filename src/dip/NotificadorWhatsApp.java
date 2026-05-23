package dip;

public class NotificadorWhatsApp implements INotificador {
    public void notificar(String mensagem) {
        System.out.println("WhatsApp enviado: " + mensagem);
    }
}

package dip;

public class NotificadorEmail implements INotificador {
    public void notificar(String mensagem) {
        System.out.println("Email enviado: " + mensagem);
    }
}

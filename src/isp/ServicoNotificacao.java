package isp;

public class ServicoNotificacao implements INotificavel {
    public void enviarNotificacao(String mensagem) {
        System.out.println("Notificação: " + mensagem);
    }
}

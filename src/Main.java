import dip.NotificadorEmail;
import dip.NotificadorSMS;
import dip.NotificadorWhatsApp;
import dip.SistemaDelivery;
import isp.GerenciadorEntregas;
import isp.GerenciadorPedidos;
import isp.ServicoNotificacao;
import isp.ServicoRelatorio;
import lsp.Bebida;
import lsp.Hamburguer;
import lsp.Pizza;
import lsp.Produto;
import ocp.FormaPagamento;
import ocp.PagamentoCartao;
import ocp.PagamentoDinheiro;
import ocp.PagamentoPix;
import srp.Pedido;
import srp.PedidoDisplay;
import srp.PedidoRepository;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- SRP ---");
        Pedido pedido = new Pedido(1);
        pedido.adicionarItem("lsp.Pizza Calabresa", 40.00);
        pedido.adicionarItem("Coca-Cola", 8.00);

        PedidoRepository repositorio = new PedidoRepository();
        repositorio.salvar(pedido);

        PedidoDisplay display = new PedidoDisplay();
        display.exibir(pedido);

        System.out.println("\n--- OCP ---");
        FormaPagamento pagamento = new PagamentoCartao();
        pagamento.pagar(pedido.getTotal());

        pagamento = new PagamentoPix();
        pagamento.pagar(pedido.getTotal());

        pagamento = new PagamentoDinheiro();
        pagamento.pagar(pedido.getTotal());

        System.out.println("\n--- LSP ---");
        Produto[] produtos = {
            new Pizza("Calabresa", 40.00),
            new Hamburguer("X-Burguer", 25.00),
            new Bebida("Suco de Laranja", 10.00)
        };

        for (Produto p : produtos) {
            System.out.println(p.getDescricao());
        }

        System.out.println("\n--- ISP ---");
        GerenciadorPedidos gerPedidos = new GerenciadorPedidos();
        gerPedidos.criarPedido(pedido);
        gerPedidos.cancelarPedido(2);

        GerenciadorEntregas gerEntregas = new GerenciadorEntregas();
        gerEntregas.agendarEntrega(1);
        gerEntregas.rastrearEntrega(1);

        ServicoNotificacao notif = new ServicoNotificacao();
        notif.enviarNotificacao("srp.Pedido confirmado!");

        ServicoRelatorio relatorio = new ServicoRelatorio();
        relatorio.gerarRelatorio();

        System.out.println("\n--- DIP ---");
        SistemaDelivery sistema = new SistemaDelivery(new NotificadorEmail());
        sistema.processarPedido(pedido);

        sistema = new SistemaDelivery(new NotificadorSMS());
        sistema.processarPedido(pedido);

        sistema = new SistemaDelivery(new NotificadorWhatsApp());
        sistema.processarPedido(pedido);
    }
}

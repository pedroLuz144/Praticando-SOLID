package lsp;

public class Pizza extends Produto {
    private String sabor;

    public Pizza(String sabor, double preco) {
        super("lsp.Pizza", preco);
        this.sabor = sabor;
    }

    public String getDescricao() {
        return "lsp.Pizza sabor " + sabor + " - R$ " + getPreco();
    }
}

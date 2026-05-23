package srp;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private List<String> itens;
    private double total;

    public Pedido(int id) {
        this.id = id;
        this.itens = new ArrayList<>();
        this.total = 0;
    }

    public void adicionarItem(String item, double preco) {
        itens.add(item);
        total += preco;
    }

    public int getId() { return id; }
    public List<String> getItens() { return itens; }
    public double getTotal() { return total; }
}

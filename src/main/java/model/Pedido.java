package model;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private String status;

    public Pedido(int id, Cliente cliente){
        this.id = id;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.status = "Criado";
    }

    public void adicionarItem(Produto produto, int quantidade){
        this.itens.add(new ItemPedido(produto, quantidade));
    }
    public double calcularTotal(){
        return itens.stream().mapToDouble(ItemPedido::getSubTotal).sum();
    }
    public int getId(){ return id;}
    public void setStatus(String status){ this.status = status; }
    public String getStatus() { return status; }
}

package service;

import model.Cliente;
import model.Pedido;
import model.Produto;

import java.util.ArrayList;
import java.util.List;

public class LojaMonolito {
    private List<Cliente> clientesDb;
    private List<Produto> produtosDb;
    private int contadorPedidos = 1;

    public LojaMonolito() {
        this.clientesDb = new ArrayList<>();
        this.produtosDb = new ArrayList<>();
        inicializarDados();
    }

    private void inicializarDados() {
        clientesDb.add(new Cliente(1, "João Silva"));
        clientesDb.add(new Cliente(2, "Maria Oliveira"));

        produtosDb.add(new Produto(101, "Notebook", 3500.00));
        produtosDb.add(new Produto(102, "Mouse Sem Fio", 150.00));
        produtosDb.add(new Produto(103, "Teclado Mecânico", 300.00));
    }

    public Cliente identificarCliente(int id) {
        return clientesDb.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public void listarProdutos() {
        System.out.println("--- CATÁLOGO DE PRODUTOS ---");
        produtosDb.forEach(System.out::println);
    }

    public Produto buscarProduto(int id) {
        return produtosDb.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public Pedido criarPedido(Cliente cliente) {
        return new Pedido(contadorPedidos++, cliente);
    }

    public void finalizarCompra(Pedido pedido) {
        System.out.println("\nIniciando checkout do pedido " + pedido.getId() + "...");

        // Chamando a instância única do Singleton
        ServicoPagamentoExterno gateway = ServicoPagamentoExterno.getInstance();

        boolean aprovado = gateway.processar(pedido);

        if (aprovado) {
            pedido.setStatus("PAGO");
            System.out.println("Pagamento APROVADO. Status do pedido: " + pedido.getStatus());
        } else {
            pedido.setStatus("FALHA_PAGAMENTO");
            System.out.println("Pagamento RECUSADO. Status do pedido: " + pedido.getStatus());
        }
    }
}
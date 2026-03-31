import model.Cliente;
import model.Pedido;
import model.Produto;
import service.LojaMonolito;

public class Main {
    public static void main(String[] args) {

        LojaMonolito backend = new LojaMonolito();


        Cliente clienteLogado = backend.identificarCliente(1);
        System.out.println("Cliente identificado: " + clienteLogado.getNome() + "\n");


        backend.listarProdutos();
        Pedido meuPedido = backend.criarPedido(clienteLogado);


        Produto p1 = backend.buscarProduto(101);
        Produto p2 = backend.buscarProduto(102);
        meuPedido.adicionarItem(p1, 1);
        meuPedido.adicionarItem(p2, 2);

        backend.finalizarCompra(meuPedido);
    }
}
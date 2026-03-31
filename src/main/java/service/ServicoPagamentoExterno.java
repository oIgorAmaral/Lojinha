package service;
import model.Pedido;

public class ServicoPagamentoExterno {
    private static ServicoPagamentoExterno instancia;
    private ServicoPagamentoExterno(){}

    public static ServicoPagamentoExterno getInstance(){
        if(instancia == null){
            instancia = new ServicoPagamentoExterno();
        }
        return instancia;
    }

    public boolean processar(Pedido pedido){
        System.out.println("[API EXTERNA] processando pagamento até R$ " + pedido.calcularTotal() + "para o pediddo" + pedido.getId());
        return true;
    }
}

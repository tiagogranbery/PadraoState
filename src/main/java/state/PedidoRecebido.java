package state;

public class PedidoRecebido implements EstadoPedido {

    @Override
    public void proximo(Pedido pedido) {
        System.out.println("Pedido indo para preparo...");
        pedido.setEstado(new EmPreparo());
    }

    @Override
    public String getNomeEstado() {
        return "Recebido";
    }
}
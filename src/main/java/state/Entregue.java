package state;

public class Entregue implements EstadoPedido {

    @Override
    public void proximo(Pedido pedido) {
        System.out.println("Pedido já foi entregue.");
    }

    @Override
    public String getNomeEstado() {
        return "Entregue";
    }
}
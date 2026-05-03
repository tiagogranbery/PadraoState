package state;

public class Pronto implements EstadoPedido {

    @Override
    public void proximo(Pedido pedido) {
        System.out.println("Pedido saiu para entrega...");
        pedido.setEstado(new Entregue());
    }

    @Override
    public String getNomeEstado() {
        return "Pronto";
    }
}
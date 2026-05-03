package state;

public interface EstadoPedido {
    void proximo(Pedido pedido);
    String getNomeEstado();
}
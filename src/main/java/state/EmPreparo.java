package state;

public class EmPreparo implements EstadoPedido {

    @Override
    public void proximo(Pedido pedido) {
        System.out.println("Pedido ficou pronto!");
        pedido.setEstado(new Pronto());
    }

    @Override
    public String getNomeEstado() {
        return "Em preparo";
    }
}
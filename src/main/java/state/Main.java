package state;

public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido();

        System.out.println("Estado: " + pedido.getEstadoAtual());

        pedido.avancarEstado();
        System.out.println("Estado: " + pedido.getEstadoAtual());

        pedido.avancarEstado();
        System.out.println("Estado: " + pedido.getEstadoAtual());

        pedido.avancarEstado();
        System.out.println("Estado: " + pedido.getEstadoAtual());

        pedido.avancarEstado(); // não muda mais
    }
}
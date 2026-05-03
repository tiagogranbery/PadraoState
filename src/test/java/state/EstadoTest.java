package state;

import org.junit.jupiter.api.Test;

public class EstadoTest {

    @Test
    void naoDeveQuebrarAoAvancarAposEntregue() {
        Pedido pedido = new Pedido();

        pedido.avancarEstado();
        pedido.avancarEstado();
        pedido.avancarEstado();
        pedido.avancarEstado(); // extra

        // só verifica se não deu erro
    }
}
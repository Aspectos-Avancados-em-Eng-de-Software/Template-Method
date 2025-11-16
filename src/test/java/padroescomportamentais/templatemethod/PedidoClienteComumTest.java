package padroescomportamentais.templatemethod;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoClienteComumTest {

    @Test
    void deveRetonarPedidoValido() {
        PedidoClienteComum pedido = new PedidoClienteComum();
        pedido.setValorTotal(50.00f); // Valor final será 52.50 (50 * 1.05)
        assertEquals("Pedido Valido", pedido.validarPedido());
    }

    @Test
    void deveRetonarPedidoInvalido() {
        PedidoClienteComum pedido = new PedidoClienteComum();
        pedido.setValorTotal(47.61f); // Valor final será 49.99 (47.61 * 1.05)
        assertEquals("Pedido Invalido", pedido.validarPedido());
    }

    @Test
    void deveRetornarInformacoes() {
        PedidoClienteComum pedido = new PedidoClienteComum();
        pedido.setValorTotal(100.00f);
        pedido.setIdPedido(10);
        pedido.setStatusPagamento("Aprovado");
        pedido.setStatusEntrega("Pendente");
        assertEquals("ClienteComum{idPedido=10, valorTotal=100.0, resultado=Pedido Valido}", pedido.getInfo());
    }

    @Test
    void deveCalcularValorFinalComTaxa() {
        PedidoClienteComum pedido = new PedidoClienteComum();
        pedido.setValorTotal(100.00f);
        assertEquals(105.00f, pedido.calcularValorFinal(), 0.01f);
    }
}

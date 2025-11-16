package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoClienteVIPTest {

    @Test
    void deveRetonarPedidoValido() {
        PedidoClienteVIP pedido = new PedidoClienteVIP();
        pedido.setValorTotal(11.12f); // Valor final será 10.008 (11.12 * 0.90)
        assertEquals("Pedido Valido", pedido.validarPedido());
    }

    @Test
    void deveRetonarPedidoInvalido() {
        PedidoClienteVIP pedido = new PedidoClienteVIP();
        pedido.setValorTotal(11.11f); // Valor final será 9.999 (11.11 * 0.90)
        assertEquals("Pedido Invalido", pedido.validarPedido());
    }

    @Test
    void deveRetornarInformacoes() {
        PedidoClienteVIP pedido = new PedidoClienteVIP();
        pedido.setValorTotal(100.00f);
        pedido.setIdPedido(1);
        pedido.setStatusPagamento("Aprovado");
        pedido.setStatusEntrega("Entregue");
        assertEquals("ClienteVIP{idPedido=1, valorTotal=100.0, resultado=Pedido Valido}", pedido.getInfo());
    }

    @Test
    void deveCalcularValorFinalComDesconto() {
        PedidoClienteVIP pedido = new PedidoClienteVIP();
        pedido.setValorTotal(100.00f);
        assertEquals(90.00f, pedido.calcularValorFinal(), 0.01f);
    }
}


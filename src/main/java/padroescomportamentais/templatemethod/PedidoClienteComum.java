package padroescomportamentais.templatemethod;

public class PedidoClienteComum extends ProcessadorDePedido {

    // Cliente Comum: Pedido é válido se o valor total for maior que R$ 50.00
    @Override
    public String validarPedido() {
        if (this.calcularValorFinal() > 50.00f) {
            return "Pedido Valido";
        }
        else {
            return "Pedido Invalido";
        }
    }

    // Sobrescreve a lógica comum para aplicar uma taxa de 5%
    @Override
    public float calcularValorFinal() {
        return this.valorTotal * 1.05f; // Taxa de 5%
    }
}
package padroescomportamentais.templatemethod;

public class PedidoClienteVIP extends ProcessadorDePedido {

    // Cliente VIP: Pedido é válido se o valor total for maior que R$ 10.00
    @Override
    public String validarPedido() {
        if (this.calcularValorFinal() > 10.00f) {
            return "Pedido Valido";
        }
        else {
            return "Pedido Invalido";
        }
    }

    // Sobrescreve a lógica comum para aplicar um desconto de 10%
    @Override
    public float calcularValorFinal() {
        return this.valorTotal * 0.90f; // Desconto de 10%
    }

    // Sobrescreve o Hook Method
    @Override
    public String getTipoCliente() {
        return "ClienteVIP";
    }
}

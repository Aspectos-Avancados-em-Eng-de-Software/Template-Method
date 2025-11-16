package padroescomportamentais.templatemethod;


public abstract class ProcessadorDePedido {

    private int idPedido;
    protected float valorTotal;
    private String statusPagamento;
    private String statusEntrega;

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public float getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(float valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getStatusPagamento() {
        return statusPagamento;
    }

    public void setStatusPagamento(String statusPagamento) {
        this.statusPagamento = statusPagamento;
    }

    public String getStatusEntrega() {
        return statusEntrega;
    }

    public void setStatusEntrega(String statusEntrega) {
        this.statusEntrega = statusEntrega;
    }

    public float calcularValorFinal() {
        return this.valorTotal;
    }

    public abstract String validarPedido();

    public String getTipoCliente() {
        return "ClienteComum";
    }

    public String processar() {
        String validacao = this.validarPedido();

        float valorFinal = this.calcularValorFinal();

        String relatorio = this.gerarRelatorio(validacao, valorFinal);

        return relatorio;
    }

    private String gerarRelatorio(String validacao, float valorFinal) {
        return "Pedido{" +
                "idPedido=" + this.idPedido +
                ", tipoCliente='" + this.getTipoCliente() + '\'' +
                ", valorTotal=" + this.valorTotal +
                ", valorFinal=" + valorFinal +
                ", validacao='" + validacao + '\'' +
                ", statusPagamento='" + this.statusPagamento + '\'' +
                ", statusEntrega='" + this.statusEntrega + '\'' +
                '}';
    }

    public String getInfo() {
        return getTipoCliente() + "{" +
                "idPedido=" + this.idPedido +
                ", valorTotal=" + this.valorTotal +
                ", resultado=" + this.validarPedido() +
                '}';
    }
}

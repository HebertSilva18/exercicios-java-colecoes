public class Pedido {
    int numero;
    String nomeCliente;
    String itemPedido;
    double valor;
    String status;

    public Pedido(int numero, String nomeCliente, String itemPedido, double valor) {
        this.numero = numero;
        this.nomeCliente = nomeCliente;
        this.itemPedido = itemPedido;
        this.valor = valor;
        this.status = "PENDENTE";
    }
}

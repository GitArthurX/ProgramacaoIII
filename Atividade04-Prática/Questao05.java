enum StatusPedido { AGUARDANDO_PAGAMENTO, PAGO, ENVIADO, ENTREGUE, CANCELADO }

class Pedido {
    int numero;
    double valor;
    StatusPedido status = StatusPedido.AGUARDANDO_PAGAMENTO;

    Pedido(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
    }

    void alterarStatus(StatusPedido status) {
        this.status = status;
    }

    void exibirStatus() {
        switch (status) {
            case AGUARDANDO_PAGAMENTO:
                System.out.println("Pedido " + numero + ": aguardando pagamento");
                break;
            case PAGO:
                System.out.println("Pedido " + numero + ": pago");
                break;
            case ENVIADO:
                System.out.println("Pedido " + numero + ": enviado");
                break;
            case ENTREGUE:
                System.out.println("Pedido " + numero + ": entregue");
                break;
            case CANCELADO:
                System.out.println("Pedido " + numero + ": cancelado");
                break;
        }
    }
}

public class Questao05 {
    public static void main(String[] args) {
        Pedido p1 = new Pedido(1, 50);
        Pedido p2 = new Pedido(2, 80);
        Pedido p3 = new Pedido(3, 120);

        p2.alterarStatus(StatusPedido.ENVIADO);
        p3.alterarStatus(StatusPedido.CANCELADO);

        p1.exibirStatus();
        p2.exibirStatus();
        p3.exibirStatus();
    }
}
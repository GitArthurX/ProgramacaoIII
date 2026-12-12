interface Pagamento {
    void processarPagamento(double valor);

    void cancelarPagamento();
}

class PagamentoCartao implements Pagamento {
    public void processarPagamento(double valor) {
        System.out.println("Cartao: pago " + valor);
    }

    public void cancelarPagamento() {
        System.out.println("Cartao: cancelado");
    }
}

class PagamentoPix implements Pagamento {
    public void processarPagamento(double valor) {
        System.out.println("Pix: pago " + valor);
    }

    public void cancelarPagamento() {
        System.out.println("Pix: cancelado");
    }
}

class PagamentoBoleto implements Pagamento {
    public void processarPagamento(double valor) {
        System.out.println("Boleto: pago " + valor);
    }

    public void cancelarPagamento() {
        System.out.println("Boleto: cancelado");
    }
}

public class Questao04 {
    public static void main(String[] args) {
        Pagamento[] pagamentos = new Pagamento[3];
        pagamentos[0] = new PagamentoCartao();
        pagamentos[1] = new PagamentoPix();
        pagamentos[2] = new PagamentoBoleto();

        for (int i = 0; i < pagamentos.length; i++) {
            pagamentos[i].processarPagamento(100);
            pagamentos[i].cancelarPagamento();
        }
    }
}
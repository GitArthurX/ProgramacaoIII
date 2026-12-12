abstract class ContaBancaria {
    String titular;
    double saldo;

    ContaBancaria(String titular) {
        this.titular = titular;
    }

    abstract boolean sacar(double valor);

    abstract void depositar(double valor);
}

class ContaCorrente extends ContaBancaria {
    ContaCorrente(String titular) {
        super(titular);
    }

    boolean sacar(double valor) {
        if (saldo >= valor + 1) {
            saldo = saldo - valor - 1;
            return true;
        }
        return false;
    }

    void depositar(double valor) {
        saldo = saldo + valor;
    }
}

class ContaPoupanca extends ContaBancaria {
    ContaPoupanca(String titular) {
        super(titular);
    }

    boolean sacar(double valor) {
        if (saldo >= valor) {
            saldo = saldo - valor;
            return true;
        }
        return false;
    }

    void depositar(double valor) {
        saldo = saldo + valor;
    }
}

public class Questao01 {
    public static void main(String[] args) {
        ContaBancaria cc = new ContaCorrente("Ana");
        ContaBancaria cp = new ContaPoupanca("Bruno");

        cc.depositar(100);
        cp.depositar(100);

        System.out.println(cc.sacar(50));
        System.out.println(cp.sacar(50));
        System.out.println(cc.sacar(49));
        System.out.println(cp.sacar(60));

        System.out.println(cc.titular + ": " + cc.saldo);
        System.out.println(cp.titular + ": " + cp.saldo);
    }
}
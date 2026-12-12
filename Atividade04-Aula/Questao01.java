abstract class ContaBancaria {
    double saldo;

    public abstract boolean sacar(double valor);

    public abstract void depositar(double valor);
}

class ContaCorrente extends ContaBancaria {
    public boolean sacar(double valor) {
        if (saldo >= valor + 1) {
            saldo = saldo - valor - 1;
            return true;
        }
        return false;
    }

    public void depositar(double valor) {
        saldo = saldo + valor;
    }
}

class ContaPoupanca extends ContaBancaria {
    public boolean sacar(double valor) {
        if (saldo >= valor) {
            saldo = saldo - valor;
            return true;
        }
        return false;
    }

    public void depositar(double valor) {
        saldo = saldo + valor;
    }
}

public class Questao01 {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente();
        cc.depositar(100);
        cc.sacar(50);
        System.out.println(cc.saldo);

        ContaPoupanca cp = new ContaPoupanca();
        cp.depositar(100);
        cp.sacar(50);
        System.out.println(cp.saldo);
    }
}
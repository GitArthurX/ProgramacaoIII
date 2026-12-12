import java.util.ArrayList;
import java.util.Iterator;

class ContaBancaria {
    int numero;
    String titular;
    double saldo;
}

public class Questao06 {
    public static void main(String[] args) {
        ArrayList<ContaBancaria> contas = new ArrayList<ContaBancaria>();

        ContaBancaria c = new ContaBancaria();
        c.numero = 1;
        c.titular = "Ana";
        c.saldo = 100;
        contas.add(c);

        c = new ContaBancaria();
        c.numero = 2;
        c.titular = "Bruno";
        c.saldo = 250;
        contas.add(c);

        c = new ContaBancaria();
        c.numero = 3;
        c.titular = "Carlos";
        c.saldo = 50;
        contas.add(c);

        double total = 0;
        Iterator<ContaBancaria> i = contas.iterator();
        while (i.hasNext()) {
            c = i.next();
            System.out.println(c.numero + " - " + c.titular);
            total = total + c.saldo;
        }

        System.out.println("Saldo total: " + total);
    }
}
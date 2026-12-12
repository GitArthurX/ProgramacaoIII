class ContaBancaria {
    private int numero;

    ContaBancaria(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return "Conta: " + numero;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) {
            return false;
        } else if (o.getClass() != this.getClass()) {
            return false;
        } else if (((ContaBancaria) o).getNumero() != this.getNumero()) {
            return false;
        } else {
            return true;
        }
    }
}

public class Questao06 {
    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria(10);
        ContaBancaria c2 = new ContaBancaria(10);

        System.out.println(c1.equals(c2));
        System.out.println(c1);
    }
}
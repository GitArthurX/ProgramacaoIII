public class Questao07 {
    static class Conta {
        double saldo;

        void depositar(double valor) {
            saldo = saldo + valor;
        }

        boolean sacar(double valor) {
            if (saldo >= valor) {
                saldo = saldo - valor;
                return true;
            }
            return false;
        }
    }

    static class ContaEspecial extends Conta {
        double limite;

        ContaEspecial(double limite) {
            this.limite = limite;
        }

        @Override
        boolean sacar(double valor) {
            if (saldo + limite >= valor) {
                saldo = saldo - valor;
                return true;
            }
            return false;
        }
    }

    static class ContaPoupanca extends Conta {
        void reajustar(double percentual) {
            depositar(saldo * percentual);
        }
    }

    static class Produto {
        String nome;
        double preco;

        Produto(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }

        @Override
        public String toString() {
            return nome + " - " + preco;
        }
    }

    static class Livro extends Produto {
        String autor;

        Livro(String nome, double preco, String autor) {
            super(nome, preco);
            this.autor = autor;
        }

        @Override
        public String toString() {
            return super.toString() + " - " + autor;
        }
    }

    static class CD extends Produto {
        int faixas;

        CD(String nome, double preco, int faixas) {
            super(nome, preco);
            this.faixas = faixas;
        }

        @Override
        public String toString() {
            return super.toString() + " - " + faixas + " faixas";
        }
    }

    static class DVD extends Produto {
        int duracao;

        DVD(String nome, double preco, int duracao) {
            super(nome, preco);
            this.duracao = duracao;
        }

        @Override
        public String toString() {
            return super.toString() + " - " + duracao + " min";
        }
    }

    public static void main(String[] args) {
        ContaEspecial ce = new ContaEspecial(100);
        ce.depositar(50);
        System.out.println(ce.sacar(120));

        ContaPoupanca cp = new ContaPoupanca();
        cp.depositar(100);
        cp.reajustar(0.1);
        System.out.println(cp.saldo);

        Produto[] produtos = {
            new Livro("Dom Casmurro", 30, "Machado"),
            new Livro("O Hobbit", 45, "Tolkien"),
            new CD("Acustico", 25, 12),
            new DVD("Matrix", 20, 136),
            new DVD("Toy Story", 15, 81)
        };

        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}
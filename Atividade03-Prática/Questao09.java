import java.util.Arrays;

public class Questao09 {
    static class Produto implements Comparable<Produto> {
        String nome;
        double preco;
        int codigo;

        Produto(String nome, double preco, int codigo) {
            this.nome = nome;
            this.preco = preco;
            this.codigo = codigo;
        }

        @Override
        public String toString() {
            return nome + " - " + preco;
        }

        @Override
        public int compareTo(Produto outro) {
            return nome.compareTo(outro.nome);
        }

        @Override
        public boolean equals(Object o) {
            return codigo == ((Produto) o).codigo;
        }
    }

    static class Livro extends Produto {
        String autor;

        Livro(String nome, double preco, int codigo, String autor) {
            super(nome, preco, codigo);
            this.autor = autor;
        }

        @Override
        public String toString() {
            return super.toString() + " - " + autor;
        }
    }

    static class CD extends Produto {
        int faixas;

        CD(String nome, double preco, int codigo, int faixas) {
            super(nome, preco, codigo);
            this.faixas = faixas;
        }

        @Override
        public String toString() {
            return super.toString() + " - " + faixas + " faixas";
        }
    }

    static class DVD extends Produto {
        int duracao;

        DVD(String nome, double preco, int codigo, int duracao) {
            super(nome, preco, codigo);
            this.duracao = duracao;
        }

        @Override
        public String toString() {
            return super.toString() + " - " + duracao + " min";
        }
    }

    static void buscar(Produto p, Produto[] produtos) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i].equals(p)) {
                System.out.println("Posicao " + i);
                return;
            }
        }
        System.out.println("Nao encontrado");
    }

    public static void main(String[] args) {
        Produto[] produtos = {
            new Livro("Dom Casmurro", 30, 1, "Machado"),
            new Livro("O Hobbit", 45, 2, "Tolkien"),
            new CD("Acustico", 25, 3, 12),
            new DVD("Matrix", 20, 4, 136),
            new DVD("Toy Story", 15, 5, 81)
        };

        for (Produto p : produtos) {
            System.out.println(p);
        }

        buscar(new DVD("Matrix", 20, 4, 136), produtos);
        buscar(new DVD("Matrix", 20, 99, 136), produtos);

        Arrays.sort(produtos);
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}
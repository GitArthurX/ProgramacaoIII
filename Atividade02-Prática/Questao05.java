class Produto {
    int id;
    String nome;
    double preco;

    void aplicarDesconto(double porcentagem) {
        preco = preco - preco * porcentagem / 100;
    }

    void exibirDetalhes() {
        System.out.printf("%d - %s - R$ %.2f%n", id, nome, preco);
    }
}

public class Questao05 {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        p1.id = 1;
        p1.nome = "Caderno";
        p1.preco = 20;

        Produto p2 = new Produto();
        p2.id = 2;
        p2.nome = "Mochila";
        p2.preco = 150;

        p1.aplicarDesconto(10);
        p2.aplicarDesconto(15);

        p1.exibirDetalhes();
        p2.exibirDetalhes();
    }
}
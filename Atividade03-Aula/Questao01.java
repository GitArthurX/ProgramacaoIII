class Livro {
    String titulo;
    String autor;

    Livro() {
        titulo = "Sem titulo";
        autor = "Desconhecido";
    }

    Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }
}

public class Questao01 {
    public static void main(String[] args) {
        Livro l1 = new Livro();
        Livro l2 = new Livro("Dom Casmurro", "Machado de Assis");

        System.out.println(l1.titulo + " - " + l1.autor);
        System.out.println(l2.titulo + " - " + l2.autor);
    }
}
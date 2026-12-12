import java.util.ArrayList;
import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> livros = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("1-Adicionar 2-Listar 3-Pesquisar 4-Remover 0-Sair");
            opcao = Integer.parseInt(scan.nextLine());

            switch (opcao) {
                case 1:
                    System.out.print("Titulo: ");
                    livros.add(scan.nextLine());
                    System.out.println("Livro adicionado");
                    break;
                case 2:
                    for (int i = 0; i < livros.size(); i++) {
                        System.out.println(i + " - " + livros.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Titulo: ");
                    int pos = livros.indexOf(scan.nextLine());
                    if (pos >= 0) {
                        System.out.println("Encontrado no indice " + pos);
                    } else {
                        System.out.println("Livro nao encontrado");
                    }
                    break;
                case 4:
                    System.out.print("Indice: ");
                    int indice = Integer.parseInt(scan.nextLine());
                    if (indice >= 0 && indice < livros.size()) {
                        livros.remove(indice);
                        System.out.println("Livro removido");
                    } else {
                        System.out.println("Indice invalido");
                    }
                    break;
            }
        }
    }
}
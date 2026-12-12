import java.util.HashMap;
import java.util.Scanner;

public class Questao03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashMap<String, Integer> pessoas = new HashMap<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Nome e idade: ");
            pessoas.put(scan.next(), scan.nextInt());
        }

        System.out.print("Buscar nome: ");
        String nome = scan.next();
        if (pessoas.containsKey(nome)) {
            System.out.println("Idade: " + pessoas.get(nome));
        } else {
            System.out.println("Nao encontrado");
        }

        System.out.print("Remover nome: ");
        pessoas.remove(scan.next());
        System.out.println(pessoas);
    }
}
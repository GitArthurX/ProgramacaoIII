import java.util.HashSet;
import java.util.Scanner;

public class Questao05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashSet<String> participantes = new HashSet<>();

        System.out.println("Digite os nomes (fim para parar):");
        String nome = scan.nextLine();
        while (!nome.equals("fim")) {
            if (!participantes.add(nome)) {
                System.out.println(nome + " ja estava inscrito");
            }
            nome = scan.nextLine();
        }

        for (String p : participantes) {
            System.out.println(p);
        }
        System.out.println("Participantes distintos: " + participantes.size());

        System.out.print("Verificar nome: ");
        if (participantes.contains(scan.nextLine())) {
            System.out.println("Inscrito");
        } else {
            System.out.println("Nao inscrito");
        }
    }
}
import java.io.File;
import java.util.Scanner;

public class Questao03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Caminho: ");
        File f = new File(scan.nextLine());

        if (!f.exists()) {
            System.out.println("Nao existe");
            return;
        }

        System.out.println("Caminho absoluto: " + f.getAbsolutePath());

        if (f.isDirectory()) {
            System.out.println("E um diretorio");
            for (String nome : f.list()) {
                System.out.println(nome);
            }
        } else {
            System.out.println("E um arquivo");
            System.out.println("Tamanho: " + f.length() + " bytes");
        }
    }
}
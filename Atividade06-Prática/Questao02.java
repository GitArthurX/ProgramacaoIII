import java.util.HashSet;
import java.util.Scanner;

public class Questao02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashSet<String> palavras = new HashSet<>();

        System.out.println("Digite palavras (fim para parar):");
        String palavra = scan.next();
        while (!palavra.equals("fim")) {
            palavras.add(palavra);
            palavra = scan.next();
        }

        for (String p : palavras) {
            System.out.println(p);
        }

        System.out.println("Digitou Java? " + palavras.contains("Java"));
        System.out.println("Palavras distintas: " + palavras.size());
    }
}
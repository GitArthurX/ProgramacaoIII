import java.util.ArrayList;
import java.util.Scanner;

public class Questao01 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        System.out.println("Digite 10 numeros:");
        for (int i = 0; i < 10; i++) {
            numeros.add(scan.nextInt());
        }

        int soma = 0;
        for (int n : numeros) {
            soma = soma + n;
        }

        System.out.println("Numeros: " + numeros);
        System.out.println("Soma: " + soma);
        System.out.println("Media: " + soma / 10.0);

        numeros.removeIf(n -> n % 2 == 0);
        System.out.println("Sem pares: " + numeros);
    }
}
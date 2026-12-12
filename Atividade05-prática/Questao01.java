import java.util.Scanner;

public class Questao01 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite dois numeros: ");
        int a = scan.nextInt();
        int b = scan.nextInt();

        try {
            System.out.println("Resultado: " + a / b);
        } catch (ArithmeticException e) {
            System.out.println("Erro: nao e possivel dividir por zero");
        }
    }
}
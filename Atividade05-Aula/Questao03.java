import java.util.Scanner;

public class Questao03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String texto = scan.nextLine();

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Numero: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Digite apenas numeros");
        } finally {
            System.out.println("Encerrando programa...");
        }
    }
}
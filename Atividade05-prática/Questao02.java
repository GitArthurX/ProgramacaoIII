import java.util.Scanner;

public class Questao02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite um numero inteiro: ");
        String texto = scan.nextLine();

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Numero convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Erro: valor nao e um inteiro valido");
        } finally {
            System.out.println("Encerrando programa...");
        }
    }
}
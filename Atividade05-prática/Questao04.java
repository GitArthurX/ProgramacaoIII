import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bruno", "Carlos", "Daniela", "Eduardo"};
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite um indice: ");
        int indice = scan.nextInt();

        try {
            System.out.println("Nome: " + nomes[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: indice invalido, use de 0 a 4");
        }
    }
}
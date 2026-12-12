import java.util.Scanner;

public class Questao06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try {
            System.out.print("Descricao: ");
            String descricao = scan.nextLine();
            System.out.print("Preco: ");
            double preco = Double.parseDouble(scan.nextLine());
            System.out.print("Quantidade: ");
            int quantidade = Integer.parseInt(scan.nextLine());

            if (preco < 0 || quantidade < 0) {
                throw new IllegalArgumentException("preco e quantidade nao podem ser negativos");
            }

            System.out.println(descricao + " - total em estoque: " + preco * quantidade);
        } catch (NumberFormatException e) {
            System.out.println("Erro: digite apenas numeros em preco e quantidade");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Encerrando programa...");
        }
    }
}
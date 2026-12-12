import java.util.Scanner;

public class Questao07 {
    static int validarIdade(String texto) throws IllegalArgumentException {
        int idade = Integer.parseInt(texto);
        if (idade < 0) {
            throw new IllegalArgumentException("idade nao pode ser negativa");
        }
        return idade;
    }

    static double validarNota(String texto) throws IllegalArgumentException {
        double nota = Double.parseDouble(texto);
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("nota deve estar entre 0 e 10");
        }
        return nota;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int aceitos = 0;
        int rejeitados = 0;

        while (true) {
            System.out.print("Nome (ou sair): ");
            String nome = scan.nextLine();
            if (nome.equals("sair")) {
                break;
            }

            try {
                System.out.print("Idade: ");
                int idade = validarIdade(scan.nextLine());
                System.out.print("Nota: ");
                double nota = validarNota(scan.nextLine());
                System.out.println("Cadastro aceito: " + nome + ", " + idade + " anos, nota " + nota);
                aceitos++;
            } catch (NumberFormatException e) {
                System.out.println("Cadastro rejeitado: digite apenas numeros");
                rejeitados++;
            } catch (IllegalArgumentException e) {
                System.out.println("Cadastro rejeitado: " + e.getMessage());
                rejeitados++;
            } finally {
                System.out.println("---");
            }
        }

        System.out.println("Aceitos: " + aceitos);
        System.out.println("Rejeitados: " + rejeitados);
    }
}
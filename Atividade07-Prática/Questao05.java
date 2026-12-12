import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Questao05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Caminho do arquivo: ");
        String caminho = scan.nextLine();

        int linhas = 0;
        int palavras = 0;
        int caracteres = 0;
        String maior = "";

        try {
            BufferedReader br = new BufferedReader(new FileReader(caminho));
            String s = br.readLine();

            while (s != null) {
                linhas++;
                caracteres = caracteres + s.length();
                if (!s.trim().isEmpty()) {
                    palavras = palavras + s.trim().split(" +").length;
                }
                if (s.length() > maior.length()) {
                    maior = s;
                }
                s = br.readLine();
            }

            br.close();

            System.out.println("Linhas: " + linhas);
            System.out.println("Palavras: " + palavras);
            System.out.println("Caracteres: " + caracteres);
            System.out.println("Maior linha: " + maior);
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo");
        }
    }
}
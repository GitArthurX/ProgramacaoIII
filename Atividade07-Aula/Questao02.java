import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Scanner;

public class Questao02 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner s = new Scanner(System.in);
        PrintStream ps = new PrintStream("saida.txt");

        String linha = s.nextLine();
        while (!linha.equals("FIM")) {
            ps.println(linha);
            linha = s.nextLine();
        }

        ps.close();
    }
}
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Questao01 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Caminho do arquivo: ");
        String nome = scan.nextLine();

        try {
            FileInputStream fis = new FileInputStream(nome);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);

            String s = br.readLine();
            while (s != null) {
                System.out.println(s);
                s = br.readLine();
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Nao foi possivel abrir o arquivo");
        }
    }
}
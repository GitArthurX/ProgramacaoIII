import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Origem: ");
        String origem = scan.nextLine();
        System.out.print("Destino: ");
        String destino = scan.nextLine();

        try {
            FileInputStream in = new FileInputStream(origem);
            FileOutputStream out = new FileOutputStream(destino);

            int b = in.read();
            while (b != -1) {
                out.write(b);
                b = in.read();
            }

            in.close();
            out.close();
            System.out.println("Copia concluida");
        } catch (IOException e) {
            System.out.println("Erro na copia: " + e.getMessage());
        }
    }
}
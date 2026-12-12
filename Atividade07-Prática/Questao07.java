import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.Scanner;

public class Questao07 {
    static Scanner scan = new Scanner(System.in);

    static void cadastrar() {
        try {
            PrintStream ps = new PrintStream(new FileOutputStream("alunos.txt", true));
            System.out.print("Nome: ");
            String nome = scan.nextLine();
            System.out.print("Curso: ");
            String curso = scan.nextLine();
            System.out.print("Nota: ");
            String nota = scan.nextLine();
            ps.println(nome + ";" + curso + ";" + nota);
            ps.close();
            System.out.println("Aluno cadastrado");
        } catch (IOException e) {
            System.out.println("Erro ao gravar");
        }
    }

    static boolean arquivoOk() {
        File f = new File("alunos.txt");
        if (!f.exists()) {
            System.out.println("Arquivo nao existe");
            return false;
        }
        if (f.length() == 0) {
            System.out.println("Arquivo vazio");
            return false;
        }
        return true;
    }

    static void listar() {
        if (!arquivoOk()) {
            return;
        }
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("alunos.txt")));
            String s = br.readLine();
            while (s != null) {
                System.out.println(s);
                s = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler");
        }
    }

    static void media() {
        if (!arquivoOk()) {
            return;
        }
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("alunos.txt")));
            double soma = 0;
            int qtd = 0;
            String s = br.readLine();
            while (s != null) {
                soma = soma + Double.parseDouble(s.split(";")[2]);
                qtd++;
                s = br.readLine();
            }
            br.close();
            System.out.println("Media: " + soma / qtd);
        } catch (Exception e) {
            System.out.println("Erro ao calcular a media");
        }
    }

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("1-Cadastrar 2-Listar 3-Media 0-Sair");
            opcao = Integer.parseInt(scan.nextLine());

            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    media();
                    break;
            }
        }
    }
}
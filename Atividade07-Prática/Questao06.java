import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Questao06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Diretorio: ");
        File dir = new File(scan.nextLine());
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("1-Existe? 2-Criar 3-Listar 4-Detalhes 5-Criar arquivo 0-Sair");
            opcao = Integer.parseInt(scan.nextLine());

            if (opcao >= 3 && !dir.isDirectory()) {
                System.out.println("Diretorio invalido");
                continue;
            }

            switch (opcao) {
                case 1:
                    if (dir.isDirectory()) {
                        System.out.println("Existe");
                    } else {
                        System.out.println("Nao existe");
                    }
                    break;
                case 2:
                    if (dir.mkdir()) {
                        System.out.println("Diretorio criado");
                    } else {
                        System.out.println("Nao foi possivel criar");
                    }
                    break;
                case 3:
                    for (String nome : dir.list()) {
                        System.out.println(nome);
                    }
                    break;
                case 4:
                    System.out.println(dir.getAbsolutePath());
                    for (File f : dir.listFiles()) {
                        System.out.println(f.getName() + " - " + f.length() + " bytes");
                    }
                    break;
                case 5:
                    System.out.print("Nome do arquivo: ");
                    try {
                        if (new File(dir, scan.nextLine()).createNewFile()) {
                            System.out.println("Arquivo criado");
                        } else {
                            System.out.println("Arquivo ja existe");
                        }
                    } catch (IOException e) {
                        System.out.println("Nao foi possivel criar o arquivo");
                    }
                    break;
            }
        }
    }
}
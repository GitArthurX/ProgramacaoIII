import java.util.HashMap;
import java.util.Scanner;

public class Questao06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashMap<String, Integer> estoque = new HashMap<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("1-Cadastrar 2-Consultar 3-Atualizar 4-Remover 5-Exibir 0-Sair");
            opcao = Integer.parseInt(scan.nextLine());
            String produto;

            switch (opcao) {
                case 1:
                case 3:
                    System.out.print("Produto: ");
                    produto = scan.nextLine();
                    if (opcao == 3 && !estoque.containsKey(produto)) {
                        System.out.println("Produto nao existe");
                        break;
                    }
                    System.out.print("Quantidade: ");
                    estoque.put(produto, Integer.parseInt(scan.nextLine()));
                    System.out.println("Salvo");
                    break;
                case 2:
                    System.out.print("Produto: ");
                    produto = scan.nextLine();
                    if (estoque.containsKey(produto)) {
                        System.out.println("Quantidade: " + estoque.get(produto));
                    } else {
                        System.out.println("Produto nao existe");
                    }
                    break;
                case 4:
                    System.out.print("Produto: ");
                    if (estoque.remove(scan.nextLine()) != null) {
                        System.out.println("Removido");
                    } else {
                        System.out.println("Produto nao existe");
                    }
                    break;
                case 5:
                    System.out.println(estoque);
                    break;
            }
        }
    }
}
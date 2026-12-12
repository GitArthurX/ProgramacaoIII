import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Questao07 {
    static double media(List<Double> notas) {
        double soma = 0;
        for (double n : notas) {
            soma = soma + n;
        }
        return soma / notas.size();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Map<String, List<Double>> alunos = new HashMap<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("1-Adicionar nota 2-Listar 3-Consultar 4-Remover 0-Sair");
            opcao = Integer.parseInt(scan.nextLine());
            String nome;

            switch (opcao) {
                case 1:
                    System.out.print("Aluno: ");
                    nome = scan.nextLine();
                    System.out.print("Nota: ");
                    double nota = Double.parseDouble(scan.nextLine());
                    if (!alunos.containsKey(nome)) {
                        alunos.put(nome, new ArrayList<>());
                    }
                    alunos.get(nome).add(nota);
                    System.out.println("Nota adicionada");
                    break;
                case 2:
                    for (String a : alunos.keySet()) {
                        System.out.println(a + " - notas: " + alunos.get(a) + " - media: " + media(alunos.get(a)));
                    }
                    break;
                case 3:
                    System.out.print("Aluno: ");
                    nome = scan.nextLine();
                    if (alunos.containsKey(nome)) {
                        System.out.println("Notas: " + alunos.get(nome) + " - media: " + media(alunos.get(nome)));
                    } else {
                        System.out.println("Aluno nao existe");
                    }
                    break;
                case 4:
                    System.out.print("Aluno: ");
                    if (alunos.remove(scan.nextLine()) != null) {
                        System.out.println("Removido");
                        System.out.println(alunos);
                    } else {
                        System.out.println("Aluno nao existe");
                    }
                    break;
            }
        }
    }
}
import java.util.Scanner;

abstract class Funcionario {
    String nome;
    int matricula;
    double salarioBase;

    Funcionario(String nome, int matricula, double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    abstract double calcularSalario();
}

class FuncionarioCLT extends Funcionario {
    FuncionarioCLT(String nome, int matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }

    double calcularSalario() {
        return salarioBase * 1.1;
    }
}

class FuncionarioComissionado extends Funcionario {
    double comissao;

    FuncionarioComissionado(String nome, int matricula, double salarioBase, double comissao) {
        super(nome, matricula, salarioBase);
        this.comissao = comissao;
    }

    double calcularSalario() {
        return salarioBase + comissao;
    }
}

public class Questao02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Comissao: ");
        double comissao = scan.nextDouble();

        Funcionario f1 = new FuncionarioCLT("Ana", 1, 2000);
        Funcionario f2 = new FuncionarioComissionado("Bruno", 2, 2000, comissao);

        System.out.println(f1.nome + ": " + f1.calcularSalario());
        System.out.println(f2.nome + ": " + f2.calcularSalario());
    }
}
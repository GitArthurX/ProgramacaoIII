import java.util.*;

public class Atividade04{
    public static void main(String[] args){
        char operacao;

        Scanner caracter = new Scanner(System.in);

        operacao = caracter.next().charAt(0); //Utiliza o charAt(0) pois o Scanner não possui um método único para o char, então utiliza o charAt(0) para pegar apenas a primeira palavra

        System.out.println(operacao);

        caracter.close();
    }
}
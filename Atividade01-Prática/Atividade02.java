import java.util.*; //Biblioteca para fazer a leitura dos valores das variáveis

public class Atividade02{
    public static void main(String[] args){
        boolean valor1;
        boolean valor2;
        boolean valor3;

        Scanner valores = new Scanner(System.in);

        valor1 = valores.nextBoolean(); 
        valor2 = valores.nextBoolean();
        valor3 = valores.nextBoolean();

        System.out.println("\n");
        System.out.println(valor1 + "\n");
        System.out.println(valor2 + "\n");
        System.out.println(valor3 + "\n");

        valores.close();
    }
}

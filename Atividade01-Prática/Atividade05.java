import java.util.*;

public class Atividade05{
    public static void main(String[] args){
        int intervalo;
        int i = 0;
        int j = 0;
        int contagem = 0;

        Scanner leitura = new Scanner(System.in);

        intervalo = leitura.nextInt();

        for(i = 2; i <= intervalo; i++){
            contagem = 0;
            for(j = 1; j <= i; j++){
                if((i%j) != 0){
                    contagem++;
                }
            }
            if(contagem +2 == i){
                System.out.println(i);
            }
        }

        leitura.close();
    }
}
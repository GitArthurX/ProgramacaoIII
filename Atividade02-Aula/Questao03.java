import java.util.ArrayList;
import java.util.Iterator;

public class Questao03 {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<String>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Carlos");
        nomes.add("Daniela");
        nomes.add("Eduardo");

        Iterator<String> i = nomes.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

        nomes.remove(2);
        System.out.println();

        i = nomes.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }
}
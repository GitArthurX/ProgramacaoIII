import java.util.ArrayList;
import java.util.Iterator;

class CadastroPessoa {
    static boolean validarNome(String nome) {
        return nome != null && nome.trim().length() >= 3;
    }

    static boolean buscar(ArrayList<String> lista, String busca) {
        Iterator<String> i = lista.iterator();
        while (i.hasNext()) {
            if (i.next().equalsIgnoreCase(busca)) {
                return true;
            }
        }
        return false;
    }
}

public class Questao07 {
    public static void main(String[] args) {
        ArrayList<String> usuarios = new ArrayList<String>();

        if (CadastroPessoa.validarNome("Ana")) usuarios.add("Ana");
        if (CadastroPessoa.validarNome("Bruno")) usuarios.add("Bruno");
        if (CadastroPessoa.validarNome("Carlos")) usuarios.add("Carlos");
        if (CadastroPessoa.validarNome("Daniela")) usuarios.add("Daniela");

        System.out.println(CadastroPessoa.buscar(usuarios, "carlos"));
        System.out.println(CadastroPessoa.buscar(usuarios, "Pedro"));
    }
}
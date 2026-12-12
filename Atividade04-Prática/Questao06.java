enum NivelAcesso { BASICO, INTERMEDIARIO, ADMIN }

class Usuario {
    String nome;
    NivelAcesso nivel;

    Usuario(String nome, NivelAcesso nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    boolean verificarPermissao(String recurso) {
        if (nivel == NivelAcesso.ADMIN) {
            return true;
        }
        if (recurso.equals("CONSULTAR")) {
            return true;
        }
        if (recurso.equals("EDITAR")) {
            return nivel == NivelAcesso.INTERMEDIARIO;
        }
        return false;
    }
}

public class Questao06 {
    public static void main(String[] args) {
        Usuario[] usuarios = new Usuario[3];
        usuarios[0] = new Usuario("Ana", NivelAcesso.BASICO);
        usuarios[1] = new Usuario("Bruno", NivelAcesso.INTERMEDIARIO);
        usuarios[2] = new Usuario("Carlos", NivelAcesso.ADMIN);

        String[] recursos = {"CONSULTAR", "EDITAR", "GERENCIAR_USUARIOS"};

        for (int i = 0; i < usuarios.length; i++) {
            for (int j = 0; j < recursos.length; j++) {
                System.out.println(usuarios[i].nome + " - " + recursos[j] + ": " + usuarios[i].verificarPermissao(recursos[j]));
            }
        }
    }
}
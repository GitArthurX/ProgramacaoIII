enum NivelAcesso { BASICO, INTERMEDIARIO, ADMIN }

class Usuario {
    String nome;
    NivelAcesso nivel;

    Usuario(String nome, NivelAcesso nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    void exibirMensagem() {
        if (nivel == NivelAcesso.BASICO) {
            System.out.println(nome + ": acesso basico");
        } else if (nivel == NivelAcesso.INTERMEDIARIO) {
            System.out.println(nome + ": acesso intermediario");
        } else {
            System.out.println(nome + ": acesso total");
        }
    }
}

public class Questao02 {
    public static void main(String[] args) {
        new Usuario("Ana", NivelAcesso.BASICO).exibirMensagem();
        new Usuario("Bruno", NivelAcesso.INTERMEDIARIO).exibirMensagem();
        new Usuario("Carlos", NivelAcesso.ADMIN).exibirMensagem();
    }
}
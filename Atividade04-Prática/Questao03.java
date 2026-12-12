interface Corredor {
    void correr();
}

interface Nadador {
    void nadar();
}

interface Ciclista {
    void pedalar();
}

class Triatleta implements Corredor, Nadador, Ciclista {
    String nome;

    Triatleta(String nome) {
        this.nome = nome;
    }

    public void correr() {
        System.out.println(nome + " correndo");
    }

    public void nadar() {
        System.out.println(nome + " nadando");
    }

    public void pedalar() {
        System.out.println(nome + " pedalando");
    }

    void mostrarModalidades() {
        correr();
        nadar();
        pedalar();
    }
}

public class Questao03 {
    public static void main(String[] args) {
        new Triatleta("Ana").mostrarModalidades();
        new Triatleta("Bruno").mostrarModalidades();
    }
}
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
    public void correr() {
        System.out.println("Correndo");
    }

    public void nadar() {
        System.out.println("Nadando");
    }

    public void pedalar() {
        System.out.println("Pedalando");
    }
}

public class Questao03 {
    public static void main(String[] args) {
        Triatleta t = new Triatleta();
        t.correr();
        t.nadar();
        t.pedalar();
    }
}
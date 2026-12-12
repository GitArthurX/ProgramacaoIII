public class Questao07 {
    enum NivelAtleta { NOVATO, AMADOR, PROFISSIONAL }

    interface Corredor {
        void correr();
    }

    interface Nadador {
        void nadar();
    }

    interface Ciclista {
        void pedalar();
    }

    static abstract class Atleta {
        String nome;
        int idade;
        NivelAtleta nivel;

        Atleta(String nome, int idade, NivelAtleta nivel) {
            this.nome = nome;
            this.idade = idade;
            this.nivel = nivel;
        }

        abstract void exibirModalidades();

        void exibirInfo() {
            System.out.println(nome + " - " + idade + " anos - " + nivel);
            exibirModalidades();
        }
    }

    static class CorredorProfissional extends Atleta implements Corredor {
        CorredorProfissional(String nome, int idade, NivelAtleta nivel) {
            super(nome, idade, nivel);
        }

        public void correr() {
            System.out.println(nome + " correndo");
        }

        void exibirModalidades() {
            correr();
        }
    }

    static class NadadorProfissional extends Atleta implements Nadador {
        NadadorProfissional(String nome, int idade, NivelAtleta nivel) {
            super(nome, idade, nivel);
        }

        public void nadar() {
            System.out.println(nome + " nadando");
        }

        void exibirModalidades() {
            nadar();
        }
    }

    static class Triatleta extends Atleta implements Corredor, Nadador, Ciclista {
        Triatleta(String nome, int idade, NivelAtleta nivel) {
            super(nome, idade, nivel);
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

        void exibirModalidades() {
            correr();
            nadar();
            pedalar();
        }
    }

    public static void main(String[] args) {
        Atleta[] atletas = new Atleta[4];
        atletas[0] = new CorredorProfissional("Ana", 25, NivelAtleta.PROFISSIONAL);
        atletas[1] = new NadadorProfissional("Bruno", 30, NivelAtleta.AMADOR);
        atletas[2] = new Triatleta("Carlos", 28, NivelAtleta.PROFISSIONAL);
        atletas[3] = new Triatleta("Daniela", 19, NivelAtleta.NOVATO);

        for (int i = 0; i < atletas.length; i++) {
            atletas[i].exibirInfo();
        }

        Triatleta t = (Triatleta) atletas[2];
        Corredor c = t;
        Nadador n = t;
        Ciclista ci = t;
        c.correr();
        n.nadar();
        ci.pedalar();
    }
}
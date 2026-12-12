class Contador {
    static int totalObjetos;

    Contador() {
        totalObjetos++;
    }

    static void mostrarTotal() {
        System.out.println("Total: " + totalObjetos);
    }
}

public class Questao02 {
    public static void main(String[] args) {
        new Contador();
        new Contador();
        new Contador();
        Contador.mostrarTotal();
    }
}
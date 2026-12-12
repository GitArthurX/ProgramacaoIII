public class Questao02 {
    static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("Numero negativo");
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        try {
            System.out.println(calcularRaiz(16));
            System.out.println(calcularRaiz(-4));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
public class Questao03 {
    static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("nao existe raiz de numero negativo");
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        int[] testes = {0, 16, -4};

        for (int i = 0; i < testes.length; i++) {
            try {
                System.out.println("Raiz de " + testes[i] + ": " + calcularRaiz(testes[i]));
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
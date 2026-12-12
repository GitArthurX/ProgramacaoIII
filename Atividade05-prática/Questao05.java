public class Questao05 {
    // throw: lanca a excecao dentro do metodo
    // throws: declara na assinatura que o metodo pode lancar a excecao
    static void validarIdade(int idade) throws IllegalArgumentException {
        if (idade < 0) {
            throw new IllegalArgumentException("idade nao pode ser negativa");
        }
        System.out.println("Idade valida: " + idade);
    }

    static void cadastrar(int idade) {
        try {
            validarIdade(idade);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        cadastrar(20);
        cadastrar(-5);
    }
}
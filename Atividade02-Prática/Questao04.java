public class Questao04 {
    public static void main(String[] args) {
        String frase = "  Programação Orientada a Objetos com Java  ";

        frase = frase.trim();
        System.out.println(frase);
        System.out.println(frase.length());
        System.out.println(frase.toUpperCase());
        System.out.println(frase.replace("Java", "Linguagem Java"));
        System.out.println(frase.charAt(5));
    }
}
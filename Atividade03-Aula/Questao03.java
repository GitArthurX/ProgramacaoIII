public class Questao03 {
    public static void main(String[] args) {
        Aluno a = new Aluno("Arthur", 20, "2024001");
        System.out.println(a.getNome() + " - " + a.getIdade() + " - " + a.getMatricula());

        a.setNome("Joao");
        a.setIdade(22);
        a.setMatricula("2024002");
        System.out.println(a.getNome() + " - " + a.getIdade() + " - " + a.getMatricula());
    }
}
class Carro {
    String marca;
    String modelo;
    int ano;

    void exibirInfo() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Ano: " + ano);
    }
}

public class Questao01 {
    public static void main(String[] args) {
        Carro c1 = new Carro();
        c1.marca = "Fiat";
        c1.modelo = "Argo";
        c1.ano = 2020;

        Carro c2 = new Carro();
        c2.marca = "Chevrolet";
        c2.modelo = "Onix";
        c2.ano = 2022;

        c1.exibirInfo();
        c2.exibirInfo();
    }
}
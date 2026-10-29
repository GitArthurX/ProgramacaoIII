public class aula2_1{
    public static class Carro{
        //Atibutos
        private String marca;
        private String modelo;
        private int ano;

        //Métodos
        void exibir_info(){
            System.out.println("Marca:" + marca + " Modelo:" + modelo + " Ano:" + ano);
        }
    }

    public static void main(String[] args){
        Carro meuCarro = new Carro();
        
        meuCarro.marca = "Volkwagem";
        meuCarro.modelo = "Voyage";
        meuCarro.ano = 2010;
        
        meuCarro.exibir_info();
    }
}
public class aula2_2 {
    public static class contador{
        private int totalObjetos = 0;


        public class contador{
            this.totalObjetos = totalObjetos + 1;
        }   

        void mostrarTotal(int totalObjetos){
            System.out.println("Qnt Total de Objetos:" + totalObjetos);
        }

    }

    public static void main(String[] args){
        contador cont1 = new contador();
        contador cont2 = new contador();
        contador cont3 = new contador();
        contador cont4 = new contador();
        contador cont5 = new contador();

        cont5.mostrarTotal();
    }
}

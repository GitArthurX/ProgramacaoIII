public static void main(){
    int fibonnachi = 1;
    int anterioranterior = 1;
    int anterior = 1;

    System.out.println(fibonnachi);

    for(int i = 0; i < 29; i++){
        System.out.println(fibonnachi);
        anterioranterior = anterior;
        anterior = fibonnachi;
        fibonnachi = anterior + anterioranterior;
    }
}

public class ex23 {
    public static void main(String[] args) {
        
        double media = calcularMedia(9, 7);
        int nota = 9;
        int nota2 = 7;

        double media;
        calcularMedia(9,7);
        media = (nota + nota2)/2;
    }
    public static void double calcularMedia(int nota, int nota2) {
        double media = (nota + nota2)/2;
        return media;
        System.out.println(media);


    }
    public static void exibirMedia(double media){
        System.out.println(media);
    }
}

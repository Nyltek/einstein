import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
    
        int numero1;
        int numero2;

        Scanner divisao = new Scanner(System.in);

        System.out.println("");
        numero1 = divisao.nextInt();
        divisao.nextLine();
        System.out.println("");
        numero2 = divisao.nextInt();

        divisao.close();

        System.out.println(numero1/numero2);

    }
}

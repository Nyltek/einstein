import java.util.Scanner;

public class ex5 {

    public static void main(String[] args) {
        
        int numero1;
        int numero2;

        Scanner subtracao = new Scanner (System.in);

        System.out.println("");
        numero1 = subtracao.nextInt();
        subtracao.nextLine();
        System.out.println("");
        numero2 = subtracao.nextInt();

        System.out.println(numero1 - numero2);

        subtracao.close();

    }
}
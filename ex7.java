import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        
        int numero1;
        int numero2;

        Scanner multiplicacao = new Scanner(System.in);

        System.out.println("");
        numero1 = multiplicacao.nextInt();
        multiplicacao.nextLine();
        System.out.println("");
        numero2 = multiplicacao.nextInt();

        multiplicacao.close();

        System.out.println(numero1*numero2);

    }
}

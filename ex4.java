import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        
        int numero1;
        int numero2;

        Scanner calculo = new Scanner (System.in);

        System.out.println("digite");
        numero1 = calculo.nextInt();
        calculo.nextLine();
        System.out.println("digito");
        numero2 = calculo.nextInt();

        calculo.close();

        System.out.println(numero1+numero2);
    }
}

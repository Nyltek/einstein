import java.util.Scanner;

public class ex8 {
    public static void main(String[] args) {
        
        int numero1; 
        int numero2;

        Scanner resto = new Scanner(System.in);

        System.out.println("");
        numero1 = resto.nextInt();
        resto.nextLine();
        System.out.println("");
        numero2 = resto.nextInt();

        resto.close();

        System.out.println(numero1 + numero2);
    }
}

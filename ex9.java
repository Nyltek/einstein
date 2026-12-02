import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {

        int produto1;
        int produto2;
        int produto3;

        Scanner compra = new Scanner(System.in);

        System.out.println("produto 1");
        produto1 = compra.nextInt();
        compra.nextLine();
        System.out.println("produto 2");
        produto2 = compra.nextInt();
        compra.nextLine();
        System.out.println("produto3");
        produto3 = compra.nextInt();

        compra.close();

        System.out.println("O total da sua compra deu: ");
        System.out.println(produto1+produto2+produto3);
    }
}

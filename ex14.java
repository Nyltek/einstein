import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        
        int valor;

        Scanner scan = new Scanner(System.in);
        valor = scan.nextInt();

        if (valor >=100) {
            System.out.println("Voce tem frete gratis"); }
            else {
            System.out.println("Tera que pagar pelo frete");

            scan.close();
            
            }
        }
    
    }

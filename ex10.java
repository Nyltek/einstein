import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        
        int numero;

        Scanner number = new Scanner(System.in);

         numero = number.nextInt();
        if (numero >= 0 ) {
            System.out.println("é um numero inteiro"); 
         } else {
                System.out.println("é um numero negativo"); 

                number.close();
            }     
        }

    }


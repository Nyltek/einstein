import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        int idade;
        String estudante = "sim";

        Scanner desconto = new Scanner (System.in);

        System.out.println("Qual a idade do cliente");
        idade = desconto.nextInt();
        desconto.nextLine();
        System.out.println("É estudante?");
        estudante = desconto.nextLine();

        if (idade >=60) {
        System.out.println("Você tem 50% de desconto"); }
            else if (estudante.equals("sim")) {
                System.out.println("voce tem 30% de desconto");
            } else {
                System.out.println("voce nao tem desconto");
                desconto.close();
            }
        }
        
    }
        
import java.util.Scanner;

public class operacoes {
    public static void main(String[] args) {
        String nome;
        int idade;
        String cidade;
        // entrada de dados no java
        
        //recebendo informações do usuario
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("What's your name");
        nome = teclado.nextLine();

        System.out.println("What's your age?");
        idade = teclado.nextInt();
        teclado.nextLine();
        System.out.println("What's your city?");
        cidade = teclado.nextLine();
        
        teclado.close();
        //saida de dados
        
        System.out.println("Welcome, " + nome);
        System.out.println("You have " + idade + " Years ");
        System.out.println("You live in " + cidade);


        int a = 15;
        int b = 5;

        int soma = a + b;
        int subtração = 15- 5;
        int divisao = 15 / 5;
        int multiplicacao = 15 * 5;
        int restoDivisao = 9 % 3;



    }    
}

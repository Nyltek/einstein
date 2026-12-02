import java.util.Scanner;
    public class ex3 {
        public static void main(String[] args) {

            String nome;
            String profissao;
            int anos;
            int salario;

            Scanner digito = new Scanner (System.in);
            
            System.out.println("Qual o seu nome");
            nome = digito.nextLine();
            System.out.println("Qual a sua profissao");
            profissao = digito.nextLine();
            System.out.println("Quantos anos de experiencia");
            anos = digito.nextInt();
            digito.nextLine();
            System.out.println("Qual sua pretensão salarial");
            salario = digito.nextInt();

            digito.close();

            
            System.out.println("Seu nome é " + nome + " com a profissao de " + profissao + " contem " + anos + " e sua pretensao salarial é " + salario );

        }
    }
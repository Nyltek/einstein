import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        
      int nota;
      
      Scanner aluno = new Scanner (System.in);

       nota = aluno.nextInt();
        if (nota >= 6) {
            System.out.println("aprovado"); } else {

                System.out.println("reprovado");
            }
            aluno.close();
        }

    }


import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        String aluno;
        String curso;
        String instituicao;
        int semestre;
        
        Scanner tecladoo = new Scanner(System.in);

        System.out.println(" qual seu nome");
        aluno = tecladoo.nextLine();
        System.out.println("Qual seu curso");
        curso = tecladoo.nextLine();
        System.out.println("Instituicao");
        instituicao = tecladoo.nextLine();
        System.out.println("semestre");
        semestre = tecladoo.nextInt();

        tecladoo.close();

        System.out.println("Aluno " + aluno);
        System.out.println("Curso" + curso);
        System.out.println("Instituicao" + instituicao);
        System.out.println("Semestre" + semestre);
        }
}

import java.util.Scanner;
    public class ex2 {
    
        public static void main(String[] args) {
            String produto;
            int codigo;
            String categoria;
            int preco;

            Scanner digito = new Scanner (System.in);

            System.out.println("Qual o produto");
            produto = digito.nextLine();
            System.out.println("Qual o codigo");
            codigo = digito.nextInt();
            digito.nextLine();
            System.out.println ("Qual a categoria");
            categoria = digito.nextLine();
            System.out.println ("Qual o preço");
            preco = digito.nextInt();

            digito.close();

            System.out.println("O produto é" + produto);
            System.out.println("o codigo é" + codigo);
            System.out.println("Categoria pertencente" + categoria);
            System.out.println("O preço é" + preco);

        }
    }
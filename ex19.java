import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {
        /*
        while - enquanto checa se algo é verdade, e se sim,
        executa o comando x vezes 
       
        while (condicao){
        }

        do while
        executa pelo menos uma vez sem chegar. depois so repete
        se for verdade
        do {
        codigo
        } while (condicao)
        */
        int inteiro;
        String palavra;

        Scanner scan = new Scanner(System.in);

        inteiro = scan.nextInt();
        scan.nextLine();
        palavra = scan.nextLine();

        int contador = 0;

        while (contador<inteiro) {
            System.out.println(palavra);
            contador++;
            scan.close();
        }

    }
}

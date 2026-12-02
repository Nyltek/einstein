import java.util.Scanner;

public class ex24 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String nome = scan.nextLine();
        exibirMensagem();
        exibirMensagem(nome);
    }
    static void exibirMensagem(){
        System.out.println("Bem vindo ao sistema.");
    }
     static void exibirMensagem(String nome){
        System.out.println("Bem vindo ao sistema," +nome);
    }
}

import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        
        String senha = "java123";
        String usuario;

        Scanner serv = new Scanner(System.in);
        usuario = serv.nextLine();

        if (senha.equals(usuario)) {
            System.out.println("acesso permitido");
        } else {
                System.out.println("acesso negado");
                serv.close();
            }
        }
    }


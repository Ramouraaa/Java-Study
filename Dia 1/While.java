import java.util.Scanner;
public class While {
    public static void main(String[] args) {
        String usuarioCadastrado = "yi9371";
        String senhaCadastrada = "123456";

        Scanner scanner = new Scanner(System.in);
        System.out.print("Usuario: ");
        String usuario = scanner.next();
        System.out.print("Senha: ");
        String senha = scanner.next();

        if(!usuario.equals(usuarioCadastrado) || !senha.equals(senhaCadastrada)) {
            for(int i = 1; i < 3; i++) {
                System.out.println("Usuario ou senha incorretos.");
                System.out.print("Usuario: ");
                usuario = scanner.next();
                System.out.print("Senha: ");
                senha = scanner.next();

                if(usuario.equals(usuarioCadastrado) && senha.equals(senhaCadastrada)) {
                    System.out.println("Login realizado com sucesso!");
                    break;
                }
                else if(i == 3) {
                    System.out.println("Tentativas esgotadas. Acesso negado.");
                }
            }
        }
        else {
            System.out.println("Login realizado com sucesso!");
        }
    }
}

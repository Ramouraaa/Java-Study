import java.util.Scanner;
public class Condition {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuarioCadastrado = "yi9371";
        String senhaCadastrada = "123456";

        System.out.print("Usuario: ");
        String usuario = scanner.next();
        System.out.print("Senha: ");
        String senha = scanner.next();

        if (usuario.equals(usuarioCadastrado) && senha.equals(senhaCadastrada)) {
            System.out.println("Login realizado com sucesso!");
        } else {
            System.out.println("Usuario ou senha incorretos.");
        }
    }
}

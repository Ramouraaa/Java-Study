import java.util.Scanner;
public class Method {
    public static void main(String[] args) {
        String usuarioCadastrado = "yi9371";
        String senhaCadastrada = "123456";

        for(int i = 1; i <= 3; i++) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Usuario: ");
            String usuario = scanner.next();
            System.out.print("Senha: ");
            String senha = scanner.next();

            if(validarLogin(usuario, senha, usuarioCadastrado, senhaCadastrada))
                break;
            else if(i == 3)
                System.out.println("Tentativas esgotadas. Acesso negado.");
        }
    }

    public static boolean validarLogin(String usuario, String senha, String usuarioCadastrado, String senhaCadastrada) {
        if(usuario.equals(usuarioCadastrado) && senha.equals(senhaCadastrada)){
            System.out.println("Login realizado com sucesso!");
            return true;
        }
        else{
            System.out.println("Usuario ou senha incorretos.");
            return false;
        }
    }
}

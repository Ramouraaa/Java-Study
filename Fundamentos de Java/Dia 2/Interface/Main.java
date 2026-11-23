package Interface;
public class Main {
    public static void main(String[] args){

        Usuario usuario1 = new Usuario("1234");

        usuario1.autentificar("12333");
        usuario1.enviarNotificacao("Olá tudo bem?");
    }
}

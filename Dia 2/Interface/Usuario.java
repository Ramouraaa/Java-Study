package Interface;
public class Usuario implements Autentificavel, Notificavel{
    String senha;

    public Usuario(String senha){
        this.senha = senha;
    }

    @Override
    public void autentificar(String senha){
        if(this.senha.equals(senha))
            System.out.println("Senha correta!");
        else
            System.out.println("Senha Incorreta!");
    }

    @Override
    public void enviarNotificacao(String mensagem){
        System.out.println(mensagem);
    }
}

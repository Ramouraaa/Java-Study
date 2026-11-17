package Enums;
public class Main{
    public static void main(String[] args){

        Semaforo cor = Semaforo.AMARELO;

        switch(cor){
            case VERMELHO:
                System.out.println("Semaforo vermelho, não avançar!");
                break;
            
            case AMARELO:
                System.out.println("Semaforo amarelo, fique em alerta!");
                break;

            case VERDE:
                System.out.println("Semaforo verde, avance!");
                break;

        }

        TipoUsuario usuario = TipoUsuario.MODERADOR;
        System.out.println(usuario.getNivel());
        
    }

    public enum DiaSemana{

        DOMINGO,
        SEGUNDA,
        TERÇA,
        QUARTA,
        QUINTA,
        SEXTA,
        SABADO
    }

    public enum Semaforo{
        VERMELHO,
        AMARELO,
        VERDE
    }

    public enum TipoUsuario{
        ADMINISTRADOR(3),
        MODERADOR(2),
        USUARIO(1);

        private int nivel;

        TipoUsuario(int nivel){
            this.nivel = nivel;
        }

        public int getNivel(){
            return nivel;
        }
    }
}
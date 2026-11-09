package Interface;
public class Computador implements Ligavel{
    
    @Override 
    public void ligar(){
        System.out.println("Computador está ligado!");
    }

    @Override
    public void desligar(){
        System.out.println("Computador está desligado!");
    }
}

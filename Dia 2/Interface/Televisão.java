package Interface;
public class Televisão implements Ligavel{
    
    @Override 
    public void ligar(){
        System.out.println("Televisão está ligada!");
    }

    @Override
    public void desligar(){
        System.out.println("Televisão está desligada!");
    }
}

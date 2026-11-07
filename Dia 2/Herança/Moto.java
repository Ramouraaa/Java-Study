package Herança;
public class Moto extends Veiculo{
    
    public Moto(String marca, String modelo){
        super(marca, modelo);
    }

    public void empinar(){
        System.out.println(marca + " está empinando...");
    }
}

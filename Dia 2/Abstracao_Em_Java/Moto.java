package Abstracao_Em_Java;
public class Moto extends Veiculo{
    
    public Moto(String marca, String modelo){
        super(marca, modelo);
    }

    public void acelerar(){
        System.out.println("Moto está acelerando.");
    }
}

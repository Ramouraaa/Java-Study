package Abstracao_Em_Java;
public class Carro extends Veiculo {
    
    public Carro(String marca, String modelo){
        super(marca, modelo);
    }

    public void acelerar(){
        System.out.println("Carro está acelerando.");
    }
}

package Herança;
public class Carro extends Veiculo {
    
    public Carro(String marca, String modelo){
        super(marca, modelo);
    }

    public void abrirPortaMalas(){
        System.out.println(marca + " está abrindo o porta-malas...");
    }
}

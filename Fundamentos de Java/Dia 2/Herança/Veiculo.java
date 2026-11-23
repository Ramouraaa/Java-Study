package Herança;
public class Veiculo {
    String marca;
    String modelo;

    public Veiculo(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }

    public void acelerar(){
        System.out.println(marca + " está acelerando...");
    }
}

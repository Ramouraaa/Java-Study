package Limites;

public class Exercicio2 {
    
    public <T extends Number> double calcularDobro(T valor){
        return valor.doubleValue() * 2;
    }
}

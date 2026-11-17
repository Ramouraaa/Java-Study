package Limites;

public class Exercicio1 {
    
    public <T extends  Number> void verificarNumero(T valor){
        System.out.println(valor.doubleValue());
    }
}

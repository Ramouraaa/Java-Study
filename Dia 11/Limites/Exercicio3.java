package Limites;

public class Exercicio3 {
    
    public <T extends Number> double maiorNumero(T valor1, T valor2){
        if(valor1.doubleValue() > valor2.doubleValue())
            return valor1.doubleValue();
        else
            return valor2.doubleValue();

    }
}

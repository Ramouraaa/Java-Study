package StreamReduce;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio5 {
    List<Double> numeros = new ArrayList<>(Arrays.asList(
        5.0, 10.0, 15.0, 20.0, 25.0, 30.0, 35.0, 40.0));

    public void desafio(){
        
        double resultado = numeros.stream()
            .filter(numero -> numero % 2 == 0)
            .map(numero -> numero * 3)
            .reduce(0.0, (acumulador, numero) -> numero + acumulador);

        System.out.println(resultado);
    }
}

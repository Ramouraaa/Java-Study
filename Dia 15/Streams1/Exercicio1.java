package Streams1;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Exercicio1 {
    private List<Integer> numeros = new ArrayList<>(Arrays.asList(5, 10, 15, 20, 25, 30, 35, 40));

    public void maiorQue(int numero1){
        numeros.stream()
            .filter(numero2 -> numero2 > numero1)
            .forEach(numero2 -> System.out.println(numero2));
    }
}

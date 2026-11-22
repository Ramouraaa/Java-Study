import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio3 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        5, 10, 15, 20, 25, 30, 35, 40));

    public void maiorQue(int numero1){
        numeros.stream()
            .filter(numero2 -> numero2 > numero1)
            .map(numero2 -> numero2 * 2)
            .forEach(numero2 -> System.out.println(numero2));
    }
}

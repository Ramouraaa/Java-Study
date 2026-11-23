package StreamsPart2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio4 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        10, 50, 20, 30, 50, 40, 20, 60, 70, 30));

    public void desafio(){
        numeros.stream()
            .distinct()
            .filter(numero -> numero > 20)
            .map(numero -> numero * 2)
            .sorted()
            .forEach(System.out::println);
    }
}

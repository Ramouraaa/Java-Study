package StreamsCollectCollectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Comparator;

public class Exercicio4 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        5, 10, 15, 20, 25, 30, 35, 40, 45, 50));

    public List<Integer> desafio(){
        return numeros.stream()
            .filter(numero -> numero > 15)
            .filter(numero -> numero % 3 != 0)
            .map(numero -> numero * 2)
            .sorted(Comparator.reverseOrder())
            .collect(Collectors.toList());
    }
}

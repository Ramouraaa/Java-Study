package StreamsPart2;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Exercicio1 {
    
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        45, 10, 80, 25, 5, 60, 30));

    public void ordemCrescente(){
        numeros.stream()
            .sorted()
            .forEach(System.out::println);
    }

    public void ordemDecrescente(){
        numeros.stream()
            .sorted(Comparator.reverseOrder())
            .forEach(System.out::println);
    }
}

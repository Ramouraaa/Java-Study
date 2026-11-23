package StreamsPart2;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Exercicio2 {
    
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        10, 20, 10, 30, 40, 20, 50, 30, 60));

    public void exibirLista(){
        numeros.stream()
            .distinct()
            .forEach(System.out::println);
    }
}

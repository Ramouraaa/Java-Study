package StreamsCollectCollectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Exercicio2 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        10, 20, 10, 30, 40, 20, 50, 30));

    public Set<Integer> semDuplicatas(){
        return numeros.stream()
            .collect(Collectors.toSet());
    }
}

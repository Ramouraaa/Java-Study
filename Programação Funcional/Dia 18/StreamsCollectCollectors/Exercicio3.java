package StreamsCollectCollectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Exercicio3{
    List<String> nomes = new ArrayList<>(Arrays.asList(
        "Ramon", "Emilia", "Subaru", "Okabe", "Garfiel"));

    public List<String> tudoMaiusculo(){
        return nomes.stream()
            .map(nome -> nome.toUpperCase())
            .collect(Collectors.toList());
    }

    public void exibirNomes(){
        System.out.println(
            nomes.stream()
                .collect(Collectors.joining(" - ")));
    }
}
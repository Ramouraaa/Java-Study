package StreamRevisao;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Exercicio1 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        5, 10, 15, 20, 25, 30, 35, 40, 45, 50));

    public void novaLista(){
        List<Integer> numerosAtt = numeros.stream()
            .filter(numero -> numero > 20)
            .map(numero -> numero * 2)
            .sorted()
            .collect(Collectors.toList());

        System.out.println(numerosAtt);
    }
}

package StreamsCollectCollectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Exercicio1 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        10, 15, 20, 25, 30, 35, 40));

    public List<Integer> maiorQue(int valor){
        return numeros.stream()
            .filter(numero -> numero > valor)
            .collect(Collectors.toList());
    }

    //Teste no Main
    /*
        Exercicio1 exercicio1 = new Exercicio1();
        List<Integer> resultado = exercicio1.maiorQue(20);
        System.out.println(resultado); */
}

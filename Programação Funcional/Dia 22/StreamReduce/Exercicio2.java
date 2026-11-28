package StreamReduce;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio2 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        2, 3, 4, 5));

    public void multiplicarLista(){
        int multi = numeros.stream()
            .reduce(1, (acumulador, numero) -> acumulador * numero);
        
        System.out.println(multi);
    }
}

package StreamReduce;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio1 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        10, 20, 30, 40, 50));

    public void somaLista(){
        int soma = numeros.stream()
            .reduce(0, (acumulador, numero) -> acumulador + numero);

        System.out.println(soma);
    }
}

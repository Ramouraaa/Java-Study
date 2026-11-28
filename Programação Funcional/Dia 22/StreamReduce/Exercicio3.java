package StreamReduce;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio3 {
    List<Integer> numeros = new ArrayList<>(Arrays.asList(
        15, 80, 25, 100, 45, 60));

    public void maiorNumero(){
        int resultado = numeros.stream()
            .reduce(Integer.MIN_VALUE, (atual, numero) -> atual > numero ? atual : numero);

        System.out.println(resultado);
    }
}

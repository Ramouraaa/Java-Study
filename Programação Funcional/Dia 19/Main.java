import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main{
    public static void main(String[] args){
        List<Integer> numeros = new ArrayList<>(Arrays.asList(
            10, 20, 30, 40, 50));
        
        int soma = numeros.stream()
            .reduce(0, (acumulador, numero) -> acumulador + numero);

        System.out.println(soma);
    }
}
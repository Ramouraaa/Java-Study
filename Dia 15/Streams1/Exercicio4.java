package Streams1;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Exercicio4 {
    
    List<Integer> idades = new ArrayList<>(
        Arrays.asList(15, 21, 42, 13, 17, 31, 27, 15, 24, 16));

    public void mais18(){
        System.out.println(
        idades.stream()
            .filter(idade -> idade >= 18)
            .count()
            + " maiores de idade");
    }
}

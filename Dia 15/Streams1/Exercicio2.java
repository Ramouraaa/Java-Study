package Streams1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio2 {
    List<String> nomes = new ArrayList<>(Arrays.asList("Ramon", "Okabe", "Emilia", "Subaru", "Kurisu"));

    public void minimoCaracteres(int numero){
        nomes.stream()
            .filter(nome -> nome.length() >= numero)
            .forEach(nome -> System.out.println(nome));
    }
}

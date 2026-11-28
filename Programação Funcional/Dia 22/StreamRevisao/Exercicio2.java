package StreamRevisao;
import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;

public class Exercicio2{
    List<String> nomes = new ArrayList<>(Arrays.asList(
        "Ramon", "Emilia", "Subaru", "Okabe", "Garfiel", "Rem", "Beatrice"));

    public void novaLista(){
        
        List<String> nomesAtt = nomes.stream()
            .filter(nome -> nome.length() > 4)
            .map(nome -> nome.toUpperCase())
            .sorted()
            .collect(Collectors.toList());

        System.out.println(nomesAtt);
    }

    public void addRem(){
        System.out.println("Quem... quem é Rem?");
    }
}

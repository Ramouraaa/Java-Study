import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio1 {
    
    List<String> nomes = new ArrayList<>(Arrays.asList(
        "Ramon", "Emilia", "Subaru", "Rem", "Echidna"));

    public void nomeMaiusculo(){
        nomes.stream()
            .map(nome -> nome.toUpperCase())
            .forEach(nome -> System.out.println(nome));
    }

    public void tamanhoNome(){
        nomes.stream()
            .map(nome -> nome.length())
            .forEach(tamanho -> System.out.println(tamanho));
    }
}

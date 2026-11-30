package Optional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Exercicio4 {
    List<String> nomes = new ArrayList<>(Arrays.asList(
        "Ramon", "Emilia", "Subaru", "Okabe", "Garfiel", "Meoreoleona"));

    public void desafio(){
        
        Optional<String> nomeEspecial = nomes.stream()
            .filter(nome -> nome.length() > 10)
            .findFirst();

        nomeEspecial.ifPresentOrElse(
            nome -> System.out.println(nome.toUpperCase()), () 
            -> System.out.println("Nome não encontrado"));
    }
}

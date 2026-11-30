package Optional;
import java.util.Optional;

public class Exercicio1 {
    Optional<String> nome = Optional.of("Ramon");
    Optional<String> vazio = Optional.empty();
    
    String shamac = null;

    Optional<String> afetados = Optional.ofNullable(shamac);

    public void exibirOptional(){
        System.out.println(nome);
        System.out.println(vazio);
        System.out.println(afetados);
    }

    public void saudacoes(){
        
        nome.ifPresent(valor -> System.out.println("Olá, " + valor + "!"));
    }
}

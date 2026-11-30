package Optional;
import java.util.Optional;

public class Exercicio2 {
    Optional<String> infinityVoid = Optional.empty();

    public void optionalVazio(){
        String resultado = infinityVoid.orElse("Usuario nao encontrado");

        System.out.println(resultado);
    }
}

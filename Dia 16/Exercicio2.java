import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio2 {
    List<Double> precos = new ArrayList<>(Arrays.asList(
        13.50, 400.00, 53.30, 92.80, 210.60));

    public void descontoPreco(int percentual){
        precos.stream()
            .map(preco -> preco * (100 - percentual) / 100)
            .forEach(preco -> System.out.println(preco));
    }
}
